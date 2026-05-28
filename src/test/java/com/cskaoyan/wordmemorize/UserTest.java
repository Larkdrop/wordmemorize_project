package com.cskaoyan.wordmemorize;

import cn.dev33.satoken.secure.SaSecureUtil;
import com.alibaba.fastjson.JSON;
import com.cskaoyan.wordmemorize.common.util.DateUtil;
import com.cskaoyan.wordmemorize.dao.entity.VocBookDO;
import com.cskaoyan.wordmemorize.dao.entity.VocCategoryDO;
import com.cskaoyan.wordmemorize.dao.mapper.UserCheckinMapper;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

@SpringBootTest
public class UserTest {

    @Resource
    UserCheckinMapper checkinMapper;

    @Test
    public void testUserTotalCheckin() {
        LocalDate date = DateUtil.getDate("2024-01-01");
        Integer totalCheckinDays = checkinMapper.getTotalCheckinDaysFromPrevLevel(1L);
        System.out.println(totalCheckinDays);
    }


    @Test
    public void getJsonString() {
        VocCategoryDO vocCategoryDO = new VocCategoryDO();
        vocCategoryDO.setId(100L);
        //vocCategoryDO.setBookCount(10);
        vocCategoryDO.setCategoryName("c100");

        String categoryJson = JSON.toJSONString(vocCategoryDO);
        System.out.println(categoryJson);

        VocBookDO vocBookDO = new VocBookDO();
        vocBookDO.setId(20L);
        vocBookDO.setBcId(100L);
        vocBookDO.setName("voc 20");
        vocBookDO.setAuthor("author 20");
        vocBookDO.setPublisher("publisher 20");
        vocBookDO.setIsbn("isbn 20");
        vocBookDO.setChapterCount(0);
        vocBookDO.setVocCount(500);

        String bookJson = JSON.toJSONString(vocBookDO);
        System.out.println(bookJson);
    }

}
