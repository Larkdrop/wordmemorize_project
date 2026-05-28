package com.cskaoyan.wordmemorize;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cskaoyan.wordmemorize.common.result.Result;
import com.cskaoyan.wordmemorize.common.upload.AliOssStorageServiceImpl;
import com.cskaoyan.wordmemorize.converter.TmpConverter;
import com.cskaoyan.wordmemorize.converter.VocConverter;
import com.cskaoyan.wordmemorize.dao.entity.*;
import com.cskaoyan.wordmemorize.dao.mapper.TmpMapper;
import com.cskaoyan.wordmemorize.dao.mapper.UserMapper;
import com.cskaoyan.wordmemorize.dao.mapper.VocChapBookMapper;
import com.cskaoyan.wordmemorize.dao.mapper.VocMapper;
import com.cskaoyan.wordmemorize.dto.admin.VocDTO;
import com.cskaoyan.wordmemorize.dto.app.DisplayChapterDTO;
import com.cskaoyan.wordmemorize.dto.admin.PageDTO;
import com.cskaoyan.wordmemorize.request.VocCommand;
import com.cskaoyan.wordmemorize.service.FileUploadService;
import com.cskaoyan.wordmemorize.service.VocService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.client.RestTemplate;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class VocTest {


    @Resource
    VocConverter vocConverter;

    @Resource
    VocService vocService;

    @Test
    public void testConvertVoc() {

        String s = "{\n" +
                "  \"id\": \"\",\n" +
                "  \"bookId\": \"1854094374856228865\",\n" +
                "  \"chapterId\": \"1854364361571360769\",\n" +
                "  \"content\": \"yuanzhi\",\n" +
                "  \"derivedId\": \"\",\n" +
                "  \"interpretations\": [\n" +
                "    {\n" +
                "      \"id\": null,\n" +
                "      \"interContent\": \"老师\",\n" +
                "      \"type\": \"n.\",\n" +
                "      \"vocId\": null\n" +
                "    },\n" +
                "    {\n" +
                "      \"id\": null,\n" +
                "      \"interContent\": \"强大的\",\n" +
                "      \"type\": \"adj.\",\n" +
                "      \"vocId\": null\n" +
                "    }\n" +
                "  ],\n" +
                "  \"ukPhonetic\": \"aaa\",\n" +
                "  \"usPhonetic\": \"bbb\",\n" +
                "  \"ukPronounciation\": \"ccc\",\n" +
                "  \"usPronounciation\": \"ddd\"\n" +
                "}";

        VocCommand vocCommand = JSON.parseObject(s, VocCommand.class);
        System.out.println(vocCommand);

        vocService.addVoc(vocCommand);

    }

    @Resource
    UserMapper userMapper;
    @Test
    public void testGetUserInfo() {
        UserDO userInfo = userMapper.getUserInfo(1L);
        System.out.println(userInfo);
    }

    @Test
    public void testUserNextLevelInfo() {
        LevelDO nextLevelInfo = userMapper.getNextLevelInfo(1L);
        System.out.println(nextLevelInfo);
    }

    @Resource
    VocMapper vocMapper;

    @Resource
    VocChapBookMapper vocChapBookMapper;
    @Test
    public void testBookListOfUsers() {
        Page<?> selectPage = new Page<>(1, 10);
        //List<VocDO> vocsOfUserBook = vocMapper.getVocsOfUserBook(1L, 1854094374856228865L, 0, 10);

        List<VocChapterDO> chapterVocsOfUserBook = userMapper.getChapterVocsOfUserBook(1L, 1854094374856228865L, 0, 10);
        LambdaQueryWrapper<VocChapBookDO> vocChapBookWrapper = new LambdaQueryWrapper<>();
        vocChapBookWrapper.eq(VocChapBookDO::getBookId, 1854094374856228865L)
                .isNotNull(VocChapBookDO::getChapterId)
                .select(VocChapBookDO::getChapterId)
                .groupBy(VocChapBookDO::getChapterId);
        int size = vocChapBookMapper.selectList(vocChapBookWrapper).size();

        PageDTO<DisplayChapterDTO> displayChapterDTOPageDTO = vocConverter.displayChapterVocList2Page(chapterVocsOfUserBook, (long)size);
        System.out.println(displayChapterDTOPageDTO);
    }


    @Test
    public void testVocDetail() {
        //VocDO vocDetail = vocMapper.getVocDetail;
        //System.out.println(vocDetail);
//        int a = 1;

//        List<UserVocExampleSentenceDO> userVocSentence
//                = vocMapper.getUserVocExampleSentence(1L, 1851796093845315586L);
//        System.out.println("aaa");

        VocDTO vocDetail = vocService.getVocDetail(1851796093845315600L, 1914492497099735041L);
    }


    @Resource
    AliOssStorageServiceImpl fileUploadService;

    @Resource
    TmpMapper tmpMapper;

    @Resource
    TmpConverter converter;
    @Test
    public void reAddVoc() throws IOException, InterruptedException {

        for (int j = 22; j <=27 ; j++) {
            File dir = new File("D:\\voice\\sement-" + j);
            File[] files = dir.listFiles(file -> file.getName().endsWith(".wav"));
            for (int i = 1; i < files.length; i += 2) {
                String name1 = files[i-1].getName();
                int index1 = name1.indexOf('.');
                String substring1 = name1.substring(0, index1);
                int index2 = substring1.lastIndexOf('-');
                String name = substring1.substring(0, index2);

                String ukUpload = fileUploadService.upload(files[i - 1]);
                String usUpload = fileUploadService.upload(files[i]);


                LambdaQueryWrapper<VocDO> queryWrapper = new LambdaQueryWrapper<>();
                queryWrapper.eq(VocDO::getContent, name);



                List<VocDO> vocDOs = vocMapper.selectList(queryWrapper);
                for (VocDO vocDO : vocDOs) {
                    vocDO.setUkPronounciation(ukUpload);
                    vocDO.setUsPronounciation(usUpload);


                    TmpDO test = converter.test(vocDO);
                    tmpMapper.insert(test);
                }

                Thread.sleep(1000);

            }

        }
    }

    @Test
    public void test() {
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        String cskaoyan = passwordEncoder.encode("cskaoyan");
        System.out.println(cskaoyan);

        boolean cskaoyan1 = passwordEncoder.matches("cskaoyan", cskaoyan);
        System.out.println(cskaoyan1);
    }


}

