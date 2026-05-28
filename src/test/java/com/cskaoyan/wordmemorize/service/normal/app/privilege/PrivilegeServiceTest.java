package com.cskaoyan.wordmemorize.service.normal.app.privilege;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cskaoyan.wordmemorize.common.constant.CommonConstant;
import com.cskaoyan.wordmemorize.converter.UserPrivilegeConverter;
import com.cskaoyan.wordmemorize.dao.entity.*;
import com.cskaoyan.wordmemorize.dao.mapper.*;
import com.cskaoyan.wordmemorize.dto.admin.*;
import com.cskaoyan.wordmemorize.dto.app.*;
import com.cskaoyan.wordmemorize.request.*;
import com.cskaoyan.wordmemorize.service.UserCheckinService;
import com.cskaoyan.wordmemorize.service.UserPrivilegeService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

@SpringBootTest
public class PrivilegeServiceTest {

    @Resource
    UserPrivilegeService userPrivilegeService;

    @Resource
    UserCheckinMapper userCheckinMapper;

    @Resource
    UserMapper userMapper;

    @Resource
    UserCheckinStatisticsMapper userCheckinStatisticsMapper;

    @Resource
    UserCheckinService userCheckinService;


    @Sql(scripts = {"/test/sql/service/privilege/userResignCard.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void userResignCard() {

        {
            // 测试补签累计升级
            userCheckinService.userResignCard(1L);


            UserCheckinStatisticsDO latestContinuousCheckinInfo
                    = userCheckinMapper.getLatestContinuousCheckinInfo(1L, LocalDate.now());

            LambdaQueryWrapper<UserCheckinDO> userCheckinWrapper = new LambdaQueryWrapper<>();
            userCheckinWrapper.eq(UserCheckinDO::getUserId, 1L)
                    .ge(UserCheckinDO::getSignDate, LocalDate.of(2025, 3, 11))
                    .le(UserCheckinDO::getSignDate, LocalDate.of(2025, 3, 15));

            List<UserCheckinDO> userCheckinDOS = userCheckinMapper.selectList(userCheckinWrapper);
            assertThat(userCheckinDOS).hasSize(5);
            LocalDate date = LocalDate.of(2025, 3, 11);
            userCheckinDOS.sort((o1, o2) -> {
                return o1.getSignDate().compareTo(o2.getSignDate());
            });
            for (UserCheckinDO userCheckinDO : userCheckinDOS) {
                assertThat(userCheckinDO.getSignDate()).isEqualTo(date);
                //assertThat(userCheckinDO.getUsn()).isEqualTo(-1L);
                assertThat(userCheckinDO.getStickNo()).isEqualTo(6L);
                assertThat(userCheckinDO.getUserId()).isEqualTo(1);
                date = date.plusDays(1);
            }

            assertThat(latestContinuousCheckinInfo.getCurContinuousDays()).isEqualTo(5);
            assertThat(latestContinuousCheckinInfo.getCurContinuousStartDate()).isEqualTo(LocalDate.of(2025, 3, 11));
            UserCheckinStatisticsDO userCheckinStatisticsDO = userCheckinStatisticsMapper.selectById(1L);
            assertThat(userCheckinStatisticsDO.getTotalDays()).isEqualTo(16);

            UserDO userDO = userMapper.selectById(1l);
            assertThat(userDO.getLevelValue()).isEqualTo(9);
            assertThat(userDO.getLevelDate()).isEqualTo(LocalDate.of(2025, 3, 15));
            assertThat(userDO.getHasSignCard()).isEqualTo(0);

        }

        {

            // 测试补签连续签到升级
            userCheckinService.userResignCard(2L);


            UserCheckinStatisticsDO latestContinuousCheckinInfo
                    = userCheckinMapper.getLatestContinuousCheckinInfo(2L, LocalDate.now());

            LambdaQueryWrapper<UserCheckinDO> userCheckinWrapper = new LambdaQueryWrapper<>();
            userCheckinWrapper.eq(UserCheckinDO::getUserId, 2L)
                    .ge(UserCheckinDO::getSignDate, LocalDate.of(2025, 3, 8))
                    .le(UserCheckinDO::getSignDate, LocalDate.of(2025, 3, 15));

            List<UserCheckinDO> userCheckinDOS = userCheckinMapper.selectList(userCheckinWrapper);
            assertThat(userCheckinDOS).hasSize(8);
            LocalDate date = LocalDate.of(2025, 3, 8);
            userCheckinDOS.sort((o1, o2) -> {
                return o1.getSignDate().compareTo(o2.getSignDate());
            });
            for (UserCheckinDO userCheckinDO : userCheckinDOS) {
                assertThat(userCheckinDO.getSignDate()).isEqualTo(date);
                assertThat(userCheckinDO.getStickNo()).isEqualTo(15L);
                assertThat(userCheckinDO.getUserId()).isEqualTo(2);
                date = date.plusDays(1);
            }

            assertThat(latestContinuousCheckinInfo.getCurContinuousDays()).isEqualTo(8);
            assertThat(latestContinuousCheckinInfo.getCurContinuousStartDate()).isEqualTo(LocalDate.of(2025, 3, 8));
            UserCheckinStatisticsDO userCheckinStatisticsDO = userCheckinStatisticsMapper.selectById(2L);
            assertThat(userCheckinStatisticsDO.getTotalDays()).isEqualTo(37);

            UserDO userDO = userMapper.selectById(2l);
            assertThat(userDO.getLevelValue()).isEqualTo(14);
            assertThat(userDO.getLevelDate()).isEqualTo(LocalDate.now());
            assertThat(userDO.getHasSignCard()).isEqualTo(0);
        }

        {
            // 连续不升级
            // 测试补签连续签到升级
            userCheckinService.userResignCard(3L);


            UserCheckinStatisticsDO latestContinuousCheckinInfo
                    = userCheckinMapper.getLatestContinuousCheckinInfo(3L, LocalDate.now());

            LambdaQueryWrapper<UserCheckinDO> userCheckinWrapper = new LambdaQueryWrapper<>();
            userCheckinWrapper.eq(UserCheckinDO::getUserId, 3L)
                    .ge(UserCheckinDO::getSignDate, LocalDate.of(2025, 3, 14))
                    .le(UserCheckinDO::getSignDate, LocalDate.of(2025, 3, 15));

            List<UserCheckinDO> userCheckinDOS = userCheckinMapper.selectList(userCheckinWrapper);
            assertThat(userCheckinDOS).hasSize(2);
            userCheckinDOS.sort((o1, o2) -> {
                return o1.getSignDate().compareTo(o2.getSignDate());
            });
            LocalDate date = LocalDate.of(2025, 3, 14);
            for (UserCheckinDO userCheckinDO : userCheckinDOS) {
                assertThat(userCheckinDO.getSignDate()).isEqualTo(date);
                assertThat(userCheckinDO.getStickNo()).isEqualTo(15L);
                assertThat(userCheckinDO.getUserId()).isEqualTo(3);
                date = date.plusDays(1);
            }

            assertThat(latestContinuousCheckinInfo.getCurContinuousDays()).isEqualTo(2);
            assertThat(latestContinuousCheckinInfo.getCurContinuousStartDate()).isEqualTo(LocalDate.of(2025, 3, 14));
            UserCheckinStatisticsDO userCheckinStatisticsDO = userCheckinStatisticsMapper.selectById(3L);
            assertThat(userCheckinStatisticsDO.getTotalDays()).isEqualTo(38);

            UserDO userDO = userMapper.selectById(3l);
            assertThat(userDO.getLevelValue()).isEqualTo(10);
            assertThat(userDO.getLevelDate()).isEqualTo(LocalDate.of(2025, 3, 13));
            assertThat(userDO.getHasSignCard()).isEqualTo(0);

        }

        {
            // 连续升到顶级
            userCheckinService.userResignCard(4L);


            UserCheckinStatisticsDO latestContinuousCheckinInfo
                    = userCheckinMapper.getLatestContinuousCheckinInfo(4L, LocalDate.now());

            LambdaQueryWrapper<UserCheckinDO> userCheckinWrapper = new LambdaQueryWrapper<>();
            userCheckinWrapper.eq(UserCheckinDO::getUserId, 4L)
                    .ge(UserCheckinDO::getSignDate, LocalDate.of(2025, 3, 10))
                    .le(UserCheckinDO::getSignDate, LocalDate.of(2025, 3, 15));

            List<UserCheckinDO> userCheckinDOS = userCheckinMapper.selectList(userCheckinWrapper);
            assertThat(userCheckinDOS).hasSize(6);
            LocalDate date = LocalDate.of(2025, 3, 10);

            userCheckinDOS.sort((o1, o2) -> {
                return o1.getSignDate().compareTo(o2.getSignDate());
            });
            for (UserCheckinDO userCheckinDO : userCheckinDOS) {
                assertThat(userCheckinDO.getSignDate()).isEqualTo(date);
                assertThat(userCheckinDO.getStickNo()).isEqualTo(15L);
                assertThat(userCheckinDO.getUserId()).isEqualTo(4);
                date = date.plusDays(1);
            }

            assertThat(latestContinuousCheckinInfo.getCurContinuousDays()).isEqualTo(6);
            assertThat(latestContinuousCheckinInfo.getCurContinuousStartDate()).isEqualTo(LocalDate.of(2025, 3, 10));
            UserCheckinStatisticsDO userCheckinStatisticsDO = userCheckinStatisticsMapper.selectById(4L);
            assertThat(userCheckinStatisticsDO.getTotalDays()).isEqualTo(43);

            UserDO userDO = userMapper.selectById(4l);
            assertThat(userDO.getLevelValue()).isEqualTo(12);
            assertThat(userDO.getLevelDate()).isEqualTo(LocalDate.of(2025, 3, 15));
            assertThat(userDO.getHasSignCard()).isEqualTo(0);

        }

    }

    @Resource
    UserFavoriteMapper userFavoriteMapper;

    @Test
    @Transactional
    @Sql(scripts = {"/test/sql/service/privilege/userFavorite.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    public void addFavorite() {

        UserFavoriteCommand firstCommand = new UserFavoriteCommand();
        firstCommand.setUserId(1L + "");
        firstCommand.setVocId(1L + "");
        firstCommand.setVocContent("voc1");
        firstCommand.setSelected(1);

        UserFavoriteCommand secondCommand = new UserFavoriteCommand();
        secondCommand.setUserId(1L + "");
        secondCommand.setVocId(4L + "");
        secondCommand.setVocContent("voc4");
        secondCommand.setSelected(1);

        List<UserFavoriteCommand> list = Arrays.asList(firstCommand, secondCommand);
        userPrivilegeService.addFavoriteBulk(list, 1L);


        LambdaQueryWrapper<UserFavoriteDO> userFavoriteWrapper = new LambdaQueryWrapper<>();
        userFavoriteWrapper.eq(UserFavoriteDO::getUserId, 1L);

        List<UserFavoriteDO> userFavoriteDOs = userFavoriteMapper.selectList(userFavoriteWrapper);
        assertThat(userFavoriteDOs).hasSize(4);

        UserFavoriteDO userFavoriteDO1 = new UserFavoriteDO();
        userFavoriteDO1.setUserId(1L);
        userFavoriteDO1.setVocId(1L);
        userFavoriteDO1.setVocContent("voc1");
        userFavoriteDO1.setSelected(1);

        UserFavoriteDO userFavoriteDO2 = new UserFavoriteDO();
        userFavoriteDO2.setUserId(1L);
        userFavoriteDO2.setVocId(2L);
        userFavoriteDO2.setVocContent("voc2");
        userFavoriteDO2.setSelected(1);

        UserFavoriteDO userFavoriteDO3 = new UserFavoriteDO();
        userFavoriteDO3.setUserId(1L);
        userFavoriteDO3.setVocId(3L);
        userFavoriteDO3.setVocContent("voc3");
        userFavoriteDO3.setSelected(0);

        UserFavoriteDO userFavoriteDO4 = new UserFavoriteDO();
        userFavoriteDO4.setUserId(1L);
        userFavoriteDO4.setVocId(4L);
        userFavoriteDO4.setVocContent("voc4");
        userFavoriteDO4.setSelected(0);

        assertThat(userFavoriteDOs).containsExactlyInAnyOrderElementsOf(
                Arrays.asList(userFavoriteDO1, userFavoriteDO2, userFavoriteDO3, userFavoriteDO4));
    }

    @Test
    @Transactional
    @Sql(scripts = {"/test/sql/service/privilege/userFavorite.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    public void cancelFavorite() {

        {
            // 多次batch删除
            Long userId = 2L;

            List<Long> longs = new ArrayList<>();
            for (long i = 4; i <= 56 ; i++) {
                longs.add(i);
            }
            userPrivilegeService.cancelFavorite(longs, userId);

            LambdaQueryWrapper<UserFavoriteDO> userFavoriteWrapper = new LambdaQueryWrapper<>();
            userFavoriteWrapper.eq(UserFavoriteDO::getUserId, userId);
            List<UserFavoriteDO> userFavoriteDOs = userFavoriteMapper.selectList(userFavoriteWrapper);

            assertThat(userFavoriteDOs).hasSize(7);
            assertThat(userFavoriteDOs).extracting(UserFavoriteDO::getVocId).containsExactlyInAnyOrderElementsOf(
                    Arrays.asList(57L, 58L, 59L, 60L, 61L, 62L, 63L));
        }

        {
            // 删除不存在的数据
            userPrivilegeService.cancelFavorite(Arrays.asList(1L, 2L, 3L), 2L);
        }

    }

    @Test
    @Transactional
    @Sql(scripts = {"/test/sql/service/privilege/userFavorite.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    public void getUserFavoriteList() {
        Long userId = 2L;
        PageRequest pageRequest = new PageRequest();
        pageRequest.setPageNum(1);
        pageRequest.setCount(2);
        PageDTO<UserFavoriteDTO> userFavoriteList
                = userPrivilegeService.getUserFavoriteList(pageRequest, userId);


        // 创建第一个 UserFavorite 对象
        UserFavoriteDTO userFavorite1 = new UserFavoriteDTO();
        userFavorite1.setVocId(4L + "");
        userFavorite1.setVocContent("voc4");
        userFavorite1.setSelected(0);


        DisplayVocInterpretationDTO vocMeaningDO41 = new DisplayVocInterpretationDTO();
        vocMeaningDO41.setId(2L + "");
        vocMeaningDO41.setType("n.");
        vocMeaningDO41.setContent("voc4 的名词释义1");

        DisplayVocInterpretationDTO vocMeaningDO42 = new DisplayVocInterpretationDTO();
        vocMeaningDO42.setId(3L + "");
        vocMeaningDO42.setType("v.");
        vocMeaningDO42.setContent("voc4 的动词释义1");

        userFavorite1.setInterpretations(Arrays.asList(vocMeaningDO41, vocMeaningDO42));

        // 创建第二个 UserFavorite 对象
        UserFavoriteDTO userFavorite2 = new UserFavoriteDTO();
        userFavorite2.setVocId(5L + "");
        userFavorite2.setVocContent("voc5");
        userFavorite2.setSelected(1);

        DisplayVocInterpretationDTO vocMeaningDO51 = new DisplayVocInterpretationDTO();
        vocMeaningDO51.setId(4L + "");
        vocMeaningDO51.setType("n.");
        vocMeaningDO51.setContent("voc5 的名词释义1");


        assertThat(userFavoriteList.getTotalCount()).isEqualTo(60);
        assertThat(userFavoriteList.getPageList()).containsExactlyInAnyOrderElementsOf(Arrays.asList(userFavorite1, userFavorite2));
        assertThat(userFavoriteList.getPageList().get(0).getInterpretations())
                .containsExactlyInAnyOrderElementsOf(Arrays.asList(vocMeaningDO41, vocMeaningDO42));
        assertThat(userFavoriteList.getPageList().get(1).getInterpretations())
                .containsExactlyInAnyOrderElementsOf(Arrays.asList(vocMeaningDO51));
    }


    @Test
    @Transactional
    @Sql(scripts = {"/test/sql/mapper/levelprivilege/addLevelPrivilege.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    public void getPrivilegeInfo() {

//        LevelPrivilegeDTO privilegeInfo
//                = userPrivilegeService.getPrivilegeInfo("my:favorite");


        LevelPrivilegeDTO levelPrivilegeDTO = new LevelPrivilegeDTO();
        levelPrivilegeDTO.setLevelValue(3);
        levelPrivilegeDTO.setPrivilegeName("收藏单词");
        levelPrivilegeDTO.setDescription("你可以收藏自己感兴趣的单词");
        levelPrivilegeDTO.setPrivilegeCode("my:favorite");
        levelPrivilegeDTO.setUseType(1);
        levelPrivilegeDTO.setExchangeType(1);
        levelPrivilegeDTO.setRequireVocBound(0);
        levelPrivilegeDTO.setFreeCount(0);

//        assertThat(privilegeInfo).isEqualTo(levelPrivilegeDTO);
    }


    @Resource
    UserPrivilegeConverter converter;



    @Resource
    UserVocExampleSentenceMapper userVocExampleSentenceMapper;

    @Test
    @Transactional
    public void addUserVocSentence() {

        Long userId = 1L;

        UserVocExampleSentenceCommand voc1Sentence = new UserVocExampleSentenceCommand();
        voc1Sentence.setUserId(userId.toString());
        voc1Sentence.setVocId(1L + "");
        voc1Sentence.setSentence("voc1 sentence");
        voc1Sentence.setVocContent("voc1");
        voc1Sentence.setMeaning("voc1 sentence sentence");
        userPrivilegeService.addUserVocSentence(voc1Sentence, userId);


        LambdaQueryWrapper<UserVocExampleSentenceDO> userVocExampleSentenceWrapper = new LambdaQueryWrapper<>();
        userVocExampleSentenceWrapper.eq(UserVocExampleSentenceDO::getUserId, userId)
              .eq(UserVocExampleSentenceDO::getVocId, 1L);

        UserVocExampleSentenceDO userVocExampleSentenceDO1 = converter.userVocExampleSentenceCommand2DO(voc1Sentence);

        UserVocExampleSentenceDO userVocExampleSentenceDO = userVocExampleSentenceMapper.selectOne(userVocExampleSentenceWrapper);
        assertThat(userVocExampleSentenceDO).isEqualTo(userVocExampleSentenceDO1);
    }


    @Test
    @Transactional
    @Sql(scripts = {"/test/sql/service/privilege/getUserVocSentence.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    public void getUserVocSentence() {

        Long userId = 1L;
        PageRequest pageRequest = new PageRequest();
        pageRequest.setPageNum(2);
        pageRequest.setCount(2);
        PageDTO<DisplayUserVocSentenceDTO> userVocSentencePage
                = userPrivilegeService.getUserVocSentence(pageRequest, userId);


        // 创建第一个 VocExampleSentenceDO 对象
        UserVocExampleSentenceDO sentence1 = new UserVocExampleSentenceDO();
        sentence1.setId(1L);
        sentence1.setUserId(1L);
        sentence1.setVocId(1L);
        sentence1.setVocContent("voc1");
        sentence1.setSentence(" voc1 sentence1");
        sentence1.setMeaning("voc1 sentence meaning1");


        // 创建第二个 VocExampleSentenceDO 对象
        UserVocExampleSentenceDO sentence2 = new UserVocExampleSentenceDO();
        sentence2.setId(2L);
        sentence2.setUserId(1L);
        sentence2.setVocId(1L);
        sentence2.setVocContent("voc1");
        sentence2.setSentence(" voc1 sentence2");
        sentence2.setMeaning("voc1 sentence meaning2");


        // 第三个对象
        UserVocExampleSentenceDO sentence3 = new UserVocExampleSentenceDO();
        sentence3.setId(3L);
        sentence3.setUserId(1L);
        sentence3.setVocId(2L);
        sentence3.setVocContent("voc2");
        sentence3.setSentence("voc2 sentence1");
        sentence3.setMeaning("voc2 sentence meaning1");

        // 第四个对象
        UserVocExampleSentenceDO sentence4 = new UserVocExampleSentenceDO();
        sentence4.setId(4L);
        sentence4.setUserId(1L);
        sentence4.setVocId(3L);
        sentence4.setVocContent("voc3");
        sentence4.setSentence("voc3 sentence1");
        sentence4.setMeaning("voc3 sentence meaning1");

        // 第一个对象
        DisplayUserVocSentenceDTO dto1 = new DisplayUserVocSentenceDTO();
        dto1.setUserId(1L + "");
        dto1.setVocId(1L + "");
        dto1.setVocContent("voc1");
        dto1.setSentences(converter.userVocSentenceDOs2DTOs(Arrays.asList(sentence1, sentence2)));


        // 第二个对象
        DisplayUserVocSentenceDTO dto2 = new DisplayUserVocSentenceDTO();
        dto2.setUserId(1L + "");
        dto2.setVocId(2L + "");
        dto2.setVocContent("voc2");
        dto2.setSentences(converter.userVocSentenceDOs2DTOs(Arrays.asList(sentence2)));

        // 第三个对象
        DisplayUserVocSentenceDTO dto3 = new DisplayUserVocSentenceDTO();
        dto3.setUserId(1L + "");
        dto3.setVocId(3L + "");
        dto3.setVocContent("voc3");
        dto3.setSentences(converter.userVocSentenceDOs2DTOs(Arrays.asList(sentence2)));

        assertThat(userVocSentencePage.getTotalCount()).isEqualTo(3);
        assertThat(userVocSentencePage.getPageList().size()).isEqualTo(1);
        assertThat(userVocSentencePage.getPageList().get(0).getSentences()).containsExactlyInAnyOrderElementsOf(
                converter.userVocSentenceDOs2DTOs(Arrays.asList(sentence4)));

    }

    @Test
    @Transactional
    @Sql(scripts = {"/test/sql/service/privilege/getUserVocSentence.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    public void updateUserVocSentence() {

        // 创建 UserVocSentenceCommand 对象
        UserVocExampleSentenceCommand first = new UserVocExampleSentenceCommand();
        // 使用 set 方法设置属性值
        first.setId(1L + "");
        first.setUserId(1L + "");
        first.setVocId(2L + "");
        first.setVocContent("voc1");
        first.setSentence("voc1 new sentence1");
        first.setMeaning("voc1 new sentence1 meaning");

        userPrivilegeService.updateUserVocSentence(first, 1L);
        LambdaQueryWrapper<UserVocExampleSentenceDO> userVocExampleSentenceWrapper = new LambdaQueryWrapper<>();
        userVocExampleSentenceWrapper.eq(UserVocExampleSentenceDO::getId, 1L);
        UserVocExampleSentenceDO userVocExampleSentenceDO = userVocExampleSentenceMapper.selectOne(userVocExampleSentenceWrapper);

        assertThat(userVocExampleSentenceDO).isEqualTo(converter.userVocExampleSentenceCommand2DO(first));
    }
    @Test
    @Transactional
    @Sql(scripts = {"/test/sql/service/privilege/deleteUserVocSentence.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    public void deleteUserVocSentence() {
        Long id = 1L;
        userPrivilegeService.deleteUserVocSentence(id);

        UserVocExampleSentenceDO userVocExampleSentenceDO = userVocExampleSentenceMapper.selectById(id);
        assertThat(userVocExampleSentenceDO).isNull();
    }


    @Resource
    UserNotRememberMapper userNotRememberMapper;
    @Resource
    UserVocRevMapper userVocRevMapper;
    @Resource
    UserVocBoundStatisticsMapper userVocBoundStatisticsMapper;

    @Test
    @Transactional
    @Sql(scripts = {"/test/sql/service/privilege/notRemember.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    public void notRemember() {
        {
            // 插入一条已经存在的
            Long userId = 1L;
            Long vocId = 1L;
            userPrivilegeService.notRemember(vocId, userId);

            LambdaQueryWrapper<UserNotRememberDO> userNotRememberWrapper = new LambdaQueryWrapper<>();
            userNotRememberWrapper.eq(UserNotRememberDO::getUserId, userId)
                    .eq(UserNotRememberDO::getVocId, vocId);
            UserNotRememberDO userNotRememberDO = userNotRememberMapper.selectOne(userNotRememberWrapper);
        }

        {
            // 插入一条不存在的
            Long userId = 1L;
            Long vocId = 2L;
            userPrivilegeService.notRemember(vocId, userId);
            LambdaQueryWrapper<UserNotRememberDO> userNotRememberWrapper = new LambdaQueryWrapper<>();
            userNotRememberWrapper.eq(UserNotRememberDO::getUserId, userId)
                   .eq(UserNotRememberDO::getVocId, vocId);
            UserNotRememberDO rememberDO = new UserNotRememberDO();
            rememberDO.setUserId(userId);
            rememberDO.setVocId(vocId);
            UserNotRememberDO userNotRememberDO = userNotRememberMapper.selectOne(userNotRememberWrapper);
            assertThat(userNotRememberDO).isEqualTo(rememberDO);

            LambdaQueryWrapper<UserVocRevDO> userVocRevWrapper = new LambdaQueryWrapper<>();
            userVocRevWrapper.eq(UserVocRevDO::getUserId, userId)
                  .eq(UserVocRevDO::getVocId, vocId);
            UserVocRevDO userVocRevDO = userVocRevMapper.selectOne(userVocRevWrapper);
            assertThat(userVocRevDO).isNull();

            UserVocBoundStatisticsDO userVocBoundStatisticsDO = userVocBoundStatisticsMapper.selectById(1L);
            assertThat(userVocBoundStatisticsDO.getAvailable()).isEqualTo(821);
            assertThat(userVocBoundStatisticsDO.getTotal()).isEqualTo(1620);
            assertThat(userVocBoundStatisticsDO.getOccupied()).isEqualTo(299);
        }

    }
    @Test
    @Transactional
    @Sql(scripts = {"/test/sql/service/privilege/cancelNotRemember.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    public void cancelNotRemember() {

        // 插入一条已经存在的
        Long userId = 1L;
        Long vocId = 1L;
        userPrivilegeService.cancelNotRemember(vocId, userId);

        LambdaQueryWrapper<UserNotRememberDO> userNotRememberWrapper = new LambdaQueryWrapper<>();
        userNotRememberWrapper.eq(UserNotRememberDO::getUserId, userId)
                .eq(UserNotRememberDO::getVocId, vocId);
        UserNotRememberDO userNotRememberDO = userNotRememberMapper.selectOne(userNotRememberWrapper);
        assertThat(userNotRememberDO).isNull();
    }




    @Test
    @Transactional
    @Sql(scripts = {"/test/sql/service/privilege/getUserReviewFillWordTopics.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    public void getUserReviewFillWordTopics() {
        ReviewSubTopicDO reviewSubTopicDO1 = new ReviewSubTopicDO();
        reviewSubTopicDO1.setId(1L);
        reviewSubTopicDO1.setTid(1L);
        reviewSubTopicDO1.setTopicItem("voc1 sub topic1");
        reviewSubTopicDO1.setSubTopicNumber(1);
        reviewSubTopicDO1.setVocId(100L);
        reviewSubTopicDO1.setVocabulary("voc1");

        ReviewSubTopicDO reviewSubTopicDO2 = new ReviewSubTopicDO();
        reviewSubTopicDO2.setId(2L);
        reviewSubTopicDO2.setTid(1L);
        reviewSubTopicDO2.setTopicItem("voc2 sub topic1");
        reviewSubTopicDO2.setSubTopicNumber(2);
        reviewSubTopicDO2.setVocId(101L);
        reviewSubTopicDO2.setVocabulary("voc2");

        ReviewSubTopicDO reviewSubTopicDO3 = new ReviewSubTopicDO();
        reviewSubTopicDO3.setId(3L);
        reviewSubTopicDO3.setTid(1L);
        reviewSubTopicDO3.setTopicItem("voc3 sub topic1");
        reviewSubTopicDO3.setSubTopicNumber(3);
        reviewSubTopicDO3.setVocId(102L);
        reviewSubTopicDO3.setVocabulary("voc3");

        ReviewSubTopicDO reviewSubTopicDO4 = new ReviewSubTopicDO();
        reviewSubTopicDO4.setId(4L);
        reviewSubTopicDO4.setTid(2L);
        reviewSubTopicDO4.setTopicItem("voc1 sub topic2");
        reviewSubTopicDO4.setSubTopicNumber(1);
        reviewSubTopicDO4.setVocId(100L);
        reviewSubTopicDO4.setVocabulary("voc1");

        ReviewSubTopicDO reviewSubTopicDO5 = new ReviewSubTopicDO();
        reviewSubTopicDO5.setId(5L);
        reviewSubTopicDO5.setTid(2L);
        reviewSubTopicDO5.setTopicItem("voc4 sub topic1");
        reviewSubTopicDO5.setSubTopicNumber(2);
        reviewSubTopicDO5.setVocId(103L);
        reviewSubTopicDO5.setVocabulary("voc4");

        ReviewSubTopicDO reviewSubTopicDO6 = new ReviewSubTopicDO();
        reviewSubTopicDO6.setId(6L);
        reviewSubTopicDO6.setTid(2L);
        reviewSubTopicDO6.setTopicItem("voc8 sub topic1");
        reviewSubTopicDO6.setSubTopicNumber(3);
        reviewSubTopicDO6.setVocId(107L);
        reviewSubTopicDO6.setVocabulary("voc8");

        ReviewSubTopicDO reviewSubTopicDO7 = new ReviewSubTopicDO();
        reviewSubTopicDO7.setId(7L);
        reviewSubTopicDO7.setTid(3L);
        reviewSubTopicDO7.setTopicItem("voc5 sub topic1");
        reviewSubTopicDO7.setSubTopicNumber(1);
        reviewSubTopicDO7.setVocId(104L);
        reviewSubTopicDO7.setVocabulary("voc5");

        ReviewSubTopicDO reviewSubTopicDO8 = new ReviewSubTopicDO();
        reviewSubTopicDO8.setId(8L);
        reviewSubTopicDO8.setTid(3L);
        reviewSubTopicDO8.setTopicItem("voc6 sub topic1");
        reviewSubTopicDO8.setSubTopicNumber(2);
        reviewSubTopicDO8.setVocId(105L);
        reviewSubTopicDO8.setVocabulary("voc6");

        ReviewSubTopicDO reviewSubTopicDO9 = new ReviewSubTopicDO();
        reviewSubTopicDO9.setId(9L);
        reviewSubTopicDO9.setTid(3L);
        reviewSubTopicDO9.setTopicItem("voc7 sub topic1");
        reviewSubTopicDO9.setSubTopicNumber(3);
        reviewSubTopicDO9.setVocId(106L);
        reviewSubTopicDO9.setVocabulary("voc7");

        ReviewSubTopicDO reviewSubTopicDO10 = new ReviewSubTopicDO();
        reviewSubTopicDO10.setId(10L);
        reviewSubTopicDO10.setTid(4L);
        reviewSubTopicDO10.setTopicItem("voc8 sub topic2");
        reviewSubTopicDO10.setSubTopicNumber(1);
        reviewSubTopicDO10.setVocId(107L);
        reviewSubTopicDO10.setVocabulary("voc8");

        ReviewSubTopicDO reviewSubTopicDO11 = new ReviewSubTopicDO();
        reviewSubTopicDO11.setId(11L);
        reviewSubTopicDO11.setTid(4L);
        reviewSubTopicDO11.setTopicItem("voc9 sub topic1");
        reviewSubTopicDO11.setSubTopicNumber(2);
        reviewSubTopicDO11.setVocId(108L);
        reviewSubTopicDO11.setVocabulary("voc9");

        ReviewSubTopicDO reviewSubTopicDO12 = new ReviewSubTopicDO();
        reviewSubTopicDO12.setId(12L);
        reviewSubTopicDO12.setTid(4L);
        reviewSubTopicDO12.setTopicItem("voc10 sub topic1");
        reviewSubTopicDO12.setSubTopicNumber(3);
        reviewSubTopicDO12.setVocId(109L);
        reviewSubTopicDO12.setVocabulary("voc10");

        TopicOptionDO option1 = new TopicOptionDO();
        option1.setId(1L);
        option1.setTid(1L);
        option1.setItem("voc1");
        option1.setIsAnswer(null);

        TopicOptionDO option2 = new TopicOptionDO();
        option2.setId(2L);
        option2.setTid(1L);
        option2.setItem("voc2");
        option2.setIsAnswer(null);

        TopicOptionDO option3 = new TopicOptionDO();
        option3.setId(3L);
        option3.setTid(1L);
        option3.setItem("voc3");
        option3.setIsAnswer(null);

        TopicOptionDO option4 = new TopicOptionDO();
        option4.setId(4L);
        option4.setTid(1L);
        option4.setItem("voc11");
        option4.setIsAnswer(null);

        TopicOptionDO option5 = new TopicOptionDO();
        option5.setId(5L);
        option5.setTid(2L);
        option5.setItem("voc1");
        option5.setIsAnswer(null);

        TopicOptionDO option6 = new TopicOptionDO();
        option6.setId(6L);
        option6.setTid(2L);
        option6.setItem("voc4");
        option6.setIsAnswer(null);

        TopicOptionDO option7 = new TopicOptionDO();
        option7.setId(7L);
        option7.setTid(2L);
        option7.setItem("voc8");
        option7.setIsAnswer(null);

        TopicOptionDO option8 = new TopicOptionDO();
        option8.setId(8L);
        option8.setTid(2L);
        option8.setItem("voc12");
        option8.setIsAnswer(null);

        TopicOptionDO option9 = new TopicOptionDO();
        option9.setId(9L);
        option9.setTid(3L);
        option9.setItem("voc5");
        option9.setIsAnswer(null);

        TopicOptionDO option10 = new TopicOptionDO();
        option10.setId(10L);
        option10.setTid(3L);
        option10.setItem("voc6");
        option10.setIsAnswer(null);

        TopicOptionDO option11 = new TopicOptionDO();
        option11.setId(11L);
        option11.setTid(3L);
        option11.setItem("voc7");
        option11.setIsAnswer(null);

        TopicOptionDO option12 = new TopicOptionDO();
        option12.setId(12L);
        option12.setTid(3L);
        option12.setItem("voc13");
        option12.setIsAnswer(null);

        TopicOptionDO option13 = new TopicOptionDO();
        option13.setId(13L);
        option13.setTid(4L);
        option13.setItem("voc8");
        option13.setIsAnswer(null);

        TopicOptionDO option14 = new TopicOptionDO();
        option14.setId(14L);
        option14.setTid(4L);
        option14.setItem("voc9");
        option14.setIsAnswer(null);

        TopicOptionDO option15 = new TopicOptionDO();
        option15.setId(15L);
        option15.setTid(4L);
        option15.setItem("voc10");
        option15.setIsAnswer(null);

        TopicOptionDO option16 = new TopicOptionDO();
        option16.setId(16L);
        option16.setTid(4L);
        option16.setItem("voc14");
        option16.setIsAnswer(null);



        {
            // 重复的一道题
            List<UserReviewFillWordDTO> userReviewFillWordTopics
                    = userPrivilegeService.getUserReviewFillWordTopics(Arrays.asList(100L, 102L));


            List<ReviewSubTopicDTO> subTopicDTOs = converter.reviewSubTopicDOs2DTOs(Arrays.asList(reviewSubTopicDO1, reviewSubTopicDO2, reviewSubTopicDO3));
            List<TopicOptionDTO> topicOptionDTOs = converter.reviewTopicOptionDOs2DTOs(Arrays.asList(option1, option2, option3, option4));


            assertThat(userReviewFillWordTopics.size()).isEqualTo(1);
            assertThat(userReviewFillWordTopics.get(0).getSubTopicDTOs()).containsExactlyInAnyOrderElementsOf(subTopicDTOs);
            //assertThat(userReviewFillWordTopics.get(0).getOptions()).containsExactlyInAnyOrderElementsOf(topicOptionDTOs);
        }

        {
            // 重复的一道题
            List<UserReviewFillWordDTO> userReviewFillWordTopics
                    = userPrivilegeService.getUserReviewFillWordTopics(Arrays.asList(100L, 104L, 107L));


            List<ReviewSubTopicDTO> subTopicDTOs1 = converter.reviewSubTopicDOs2DTOs(Arrays.asList(reviewSubTopicDO1, reviewSubTopicDO2, reviewSubTopicDO3));
            List<TopicOptionDTO> topicOptionDTOs1 = converter.reviewTopicOptionDOs2DTOs(Arrays.asList(option1, option2, option3, option4));


            List<ReviewSubTopicDTO> subTopicDTOs2 = converter.reviewSubTopicDOs2DTOs(Arrays.asList(reviewSubTopicDO4, reviewSubTopicDO5, reviewSubTopicDO6));
            List<TopicOptionDTO> topicOptionDTOs2 = converter.reviewTopicOptionDOs2DTOs(Arrays.asList(option5, option6, option7, option8));

            List<ReviewSubTopicDTO> subTopicDTOs3 = converter.reviewSubTopicDOs2DTOs(Arrays.asList(reviewSubTopicDO7, reviewSubTopicDO8, reviewSubTopicDO9));
            List<TopicOptionDTO> topicOptionDTOs3 = converter.reviewTopicOptionDOs2DTOs(Arrays.asList(option9, option10, option11, option12));

            assertThat(userReviewFillWordTopics.size()).isEqualTo(3);
            assertThat(userReviewFillWordTopics.get(0).getSubTopicDTOs()).containsExactlyInAnyOrderElementsOf(subTopicDTOs1);
            //assertThat(userReviewFillWordTopics.get(0).getOptions()).containsExactlyInAnyOrderElementsOf(topicOptionDTOs1);

            assertThat(userReviewFillWordTopics.get(1).getSubTopicDTOs()).containsExactlyInAnyOrderElementsOf(subTopicDTOs2);
            //assertThat(userReviewFillWordTopics.get(1).getOptions()).containsExactlyInAnyOrderElementsOf(topicOptionDTOs2);

            assertThat(userReviewFillWordTopics.get(2).getSubTopicDTOs()).containsExactlyInAnyOrderElementsOf(subTopicDTOs3);
            //assertThat(userReviewFillWordTopics.get(2).getOptions()).containsExactlyInAnyOrderElementsOf(topicOptionDTOs3);

        }


    }

    @Test
    @Transactional
    @Sql(scripts = {"/test/sql/service/privilege/getVocSingleChoiceTopic.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    public void getVocSingleChoiceTopic() {

        // 创建第一个 ReviewTopicDO 对象
        ReviewTopicDO reviewTopic1 = new ReviewTopicDO();
        reviewTopic1.setId(1L);
        reviewTopic1.setVocId(100L);
        reviewTopic1.setTopicType(1);
        reviewTopic1.setVocabulary("voc1");
        reviewTopic1.setTopic("voc1 topic1");

        // 创建第二个 ReviewTopicDO 对象
        ReviewTopicDO reviewTopic2 = new ReviewTopicDO();
        reviewTopic2.setId(2L);
        reviewTopic2.setVocId(100L);
        reviewTopic2.setTopicType(1);
        reviewTopic2.setVocabulary("voc1");
        reviewTopic2.setTopic("voc1 topic2");
        // 创建第一个 ReviewTopicDO 对象
        ReviewTopicDO reviewTopic3 = new ReviewTopicDO();
        reviewTopic3.setId(3L);
        reviewTopic3.setVocId(101L);
        reviewTopic3.setTopicType(1);
        reviewTopic3.setVocabulary("voc2");
        reviewTopic3.setTopic("voc2 topic1");

        // 创建第二个 ReviewTopicDO 对象
        ReviewTopicDO reviewTopic4 = new ReviewTopicDO();
        reviewTopic4.setId(4L);
        reviewTopic4.setVocId(102L);
        reviewTopic4.setTopicType(1);
        reviewTopic4.setVocabulary("voc3");
        reviewTopic4.setTopic("voc3 topic1");


        TopicOptionDO topicOption1 = new TopicOptionDO();
        topicOption1.setId(1L);
        topicOption1.setTid(1L);
        topicOption1.setItem("voc1");
        topicOption1.setIsAnswer(1);
        topicOption1.setOptionNumber(1);

        // 创建第二个 TopicOptionDO 对象
        TopicOptionDO topicOption2 = new TopicOptionDO();
        topicOption2.setId(2L);
        topicOption2.setTid(1L);
        topicOption2.setItem("voc5");
        topicOption2.setIsAnswer(0);
        topicOption2.setOptionNumber(2);

        TopicOptionDO topicOption3 = new TopicOptionDO();
        topicOption3.setId(3L);
        topicOption3.setTid(1L);
        topicOption3.setItem("voc6");
        topicOption3.setIsAnswer(0);
        topicOption3.setOptionNumber(3);

        TopicOptionDO topicOption4 = new TopicOptionDO();
        topicOption4.setId(4L);
        topicOption4.setTid(1L);
        topicOption4.setItem("voc7");
        topicOption4.setIsAnswer(0);
        topicOption4.setOptionNumber(4);


        TopicOptionDO topicOption5 = new TopicOptionDO();
        topicOption5.setId(5L);
        topicOption5.setTid(2L);
        topicOption5.setItem("voc1");
        topicOption5.setIsAnswer(1);
        //topicOption5.setOptionNumber(null);

        // 创建第二个 TopicOptionDO 对象
        TopicOptionDO topicOption6 = new TopicOptionDO();
        topicOption6.setId(6L);
        topicOption6.setTid(2L);
        topicOption6.setItem("voc8");
        topicOption6.setIsAnswer(0);
        //topicOption6.setSubTopicNumber(null);

        TopicOptionDO topicOption7 = new TopicOptionDO();
        topicOption7.setId(7L);
        topicOption7.setTid(2L);
        topicOption7.setItem("voc9");
        topicOption7.setIsAnswer(0);
        //topicOption7.setSubTopicNumber(null);

        TopicOptionDO topicOption8 = new TopicOptionDO();
        topicOption8.setId(8L);
        topicOption8.setTid(2L);
        topicOption8.setItem("voc10");
        topicOption8.setIsAnswer(0);
        //topicOption8.setSubTopicNumber(null);


        TopicOptionDO topicOption9 = new TopicOptionDO();
        topicOption9.setId(9L);
        topicOption9.setTid(3L);
        topicOption9.setItem("voc2");
        topicOption9.setIsAnswer(1);
        //topicOption9.setSubTopicNumber(null);

        // 创建第二个 TopicOptionDO 对象
        TopicOptionDO topicOption10 = new TopicOptionDO();
        topicOption10.setId(10L);
        topicOption10.setTid(3L);
        topicOption10.setItem("voc11");
        topicOption10.setIsAnswer(0);
        //topicOption10.setSubTopicNumber(null);

        TopicOptionDO topicOption11 = new TopicOptionDO();
        topicOption11.setId(11L);
        topicOption11.setTid(3L);
        topicOption11.setItem("voc12");
        topicOption11.setIsAnswer(0);
        //topicOption11.setSubTopicNumber(null);

        TopicOptionDO topicOption12 = new TopicOptionDO();
        topicOption12.setId(12L);
        topicOption12.setTid(3L);
        topicOption12.setItem("voc13");
        topicOption12.setIsAnswer(0);
        //topicOption12.setSubTopicNumber(null);

        TopicOptionDO topicOption13 = new TopicOptionDO();
        topicOption13.setId(13L);
        topicOption13.setTid(4L);
        topicOption13.setItem("voc3");
        topicOption13.setIsAnswer(1);
        //topicOption13.setSubTopicNumber(null);

        // 创建第二个 TopicOptionDO 对象
        TopicOptionDO topicOption14 = new TopicOptionDO();
        topicOption14.setId(14L);
        topicOption14.setTid(4L);
        topicOption14.setItem("voc14");
        topicOption14.setIsAnswer(0);
        //topicOption14.setSubTopicNumber(null);

        TopicOptionDO topicOption15 = new TopicOptionDO();
        topicOption15.setId(15L);
        topicOption15.setTid(4L);
        topicOption15.setItem("voc15");
        topicOption15.setIsAnswer(0);
        //topicOption15.setSubTopicNumber(null);

        TopicOptionDO topicOption16 = new TopicOptionDO();
        topicOption16.setId(16L);
        topicOption16.setTid(4L);
        topicOption16.setItem("voc16");
        topicOption16.setIsAnswer(0);
        //topicOption16.setSubTopicNumber(null);

        {
            // 重复一道题
            List<UserReviewSingleChoiceDTO> userReviewSingleChoiceDTOs
                    = converter.reviewTopicDOs2DTOs(Arrays.asList(reviewTopic2));

            List<UserReviewSingleChoiceDTO> vocSingleChoiceTopic
                    = userPrivilegeService.getVocSingleChoiceTopic(Arrays.asList(100L));

            assertThat(vocSingleChoiceTopic.size()).isEqualTo(1);
            assertThat(vocSingleChoiceTopic).containsExactlyInAnyOrderElementsOf(userReviewSingleChoiceDTOs);
            List<TopicOptionDO> list = Arrays.asList(topicOption5, topicOption6, topicOption7, topicOption8);
            List<TopicOptionDTO> topicOptionDTOs = converter.reviewTopicOptionDOs2DTOs(list);
            assertThat(vocSingleChoiceTopic.get(0).getOptions()).containsExactlyInAnyOrderElementsOf(topicOptionDTOs);
        }

        {
            // 重复一道题
            List<UserReviewSingleChoiceDTO> userReviewSingleChoiceDTOs
                    = converter.reviewTopicDOs2DTOs(Arrays.asList(reviewTopic2, reviewTopic3,reviewTopic4));

            List<UserReviewSingleChoiceDTO> vocSingleChoiceTopic
                    = userPrivilegeService.getVocSingleChoiceTopic(Arrays.asList(100L, 101L, 102L));

            assertThat(vocSingleChoiceTopic.size()).isEqualTo(3);
            assertThat(vocSingleChoiceTopic).containsExactlyInAnyOrderElementsOf(userReviewSingleChoiceDTOs);
            List<TopicOptionDO> list1 = Arrays.asList(topicOption5, topicOption6, topicOption7, topicOption8);
            List<TopicOptionDTO> topicOptionDTOs = converter.reviewTopicOptionDOs2DTOs(list1);
            assertThat(vocSingleChoiceTopic.get(0).getOptions()).containsExactlyInAnyOrderElementsOf(topicOptionDTOs);

            List<TopicOptionDO> list2 = Arrays.asList(topicOption9, topicOption10, topicOption11, topicOption12);
            List<TopicOptionDTO> topicOptionDTOs2 = converter.reviewTopicOptionDOs2DTOs(list2);
            assertThat(vocSingleChoiceTopic.get(1).getOptions()).containsExactlyInAnyOrderElementsOf(topicOptionDTOs2);

            List<TopicOptionDO> list3 = Arrays.asList(topicOption13, topicOption14, topicOption15, topicOption16);
            List<TopicOptionDTO> topicOptionDTOs3 = converter.reviewTopicOptionDOs2DTOs(list3);
            assertThat(vocSingleChoiceTopic.get(2).getOptions()).containsExactlyInAnyOrderElementsOf(topicOptionDTOs3);
        }

    }

    @Test
    @Transactional
    @Sql(scripts = {"/test/sql/service/privilege/getAIReviewReadOptions.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    public void getAIReviewReadOptions() {

        List<UserVocAISituationDTO> aiReviewReadOptions = userPrivilegeService.getAIReviewReadOptions();

        UserVocAISituationDO first = new UserVocAISituationDO();
        first.setId(1L);
        first.setName("小初高");
        first.setStatus(1);
        first.setDescription("适合小学，初中，高中学生");

        UserVocAISituationOptionDO firstOption1 = new UserVocAISituationOptionDO();
        firstOption1.setId(1L);
        firstOption1.setName("小学");
        firstOption1.setDescription("适合小学生，贴近小学教材");
        firstOption1.setSituationId(1L);

        UserVocAISituationOptionDO firstOption2 = new UserVocAISituationOptionDO();
        firstOption2.setId(2L);
        firstOption2.setName("初中");
        firstOption2.setDescription("适合初中生, 贴近初中教材");
        firstOption2.setSituationId(1L);

        UserVocAISituationOptionDO firstOption3 = new UserVocAISituationOptionDO();
        firstOption3.setId(3L);
        firstOption3.setName("高中");
        firstOption3.setDescription("适合高中生, 贴近高中教材");
        firstOption3.setSituationId(1L);

        first.setOptions(Arrays.asList(firstOption1,firstOption2, firstOption3));


        UserVocAISituationDO second = new UserVocAISituationDO();
        second.setId(2L);
        second.setName("故事");
        second.setStatus(1);
        second.setDescription("故事短文");

        UserVocAISituationOptionDO secondOption1 = new UserVocAISituationOptionDO();
        secondOption1.setId(4L);
        secondOption1.setName("传奇故事");
        secondOption1.setDescription("");
        secondOption1.setSituationId(2L);

        UserVocAISituationOptionDO secondOption2 = new UserVocAISituationOptionDO();
        secondOption2.setId(5L);
        secondOption2.setName("童话故事");
        secondOption2.setDescription("");
        secondOption2.setSituationId(2L);

        UserVocAISituationOptionDO secondOption3 = new UserVocAISituationOptionDO();
        secondOption3.setId(6L);
        secondOption3.setName("科幻故事");
        secondOption3.setDescription("");
        secondOption3.setSituationId(2L);

        UserVocAISituationOptionDO secondOption4 = new UserVocAISituationOptionDO();
        secondOption4.setId(7L);
        secondOption4.setName("历史故事");
        secondOption4.setDescription("");
        secondOption4.setSituationId(2L);

        UserVocAISituationOptionDO secondOption5 = new UserVocAISituationOptionDO();
        secondOption5.setId(8L);
        secondOption5.setName("爱情故事");
        secondOption5.setDescription("");
        secondOption5.setSituationId(2L);
        second.setOptions(Arrays.asList(secondOption1,secondOption2, secondOption3,secondOption4,secondOption5));


        UserVocAISituationDO third = new UserVocAISituationDO();
        third.setId(3L);
        third.setName("对话");
        third.setStatus(1);
        third.setDescription("短篇对话");

        UserVocAISituationOptionDO thirdOption1 = new UserVocAISituationOptionDO();
        thirdOption1.setId(9L);
        thirdOption1.setName("日常对话");
        thirdOption1.setDescription("");
        thirdOption1.setSituationId(3L);

        UserVocAISituationOptionDO thirdOption2 = new UserVocAISituationOptionDO();
        thirdOption2.setId(10L);
        thirdOption2.setName("旅游对话");
        thirdOption2.setDescription("");
        thirdOption2.setSituationId(3L);

        UserVocAISituationOptionDO thirdOption3 = new UserVocAISituationOptionDO();
        thirdOption3.setId(11L);
        thirdOption3.setName("学术对话");
        thirdOption3.setDescription("");
        thirdOption3.setSituationId(3L);
        third.setOptions(Arrays.asList(thirdOption1,thirdOption2, thirdOption3));

        UserVocAISituationDTO firstDTO = converter.userVocAISituationDO2DTO(first);
        UserVocAISituationDTO secondDTO = converter.userVocAISituationDO2DTO(second);
        UserVocAISituationDTO thirdDTO = converter.userVocAISituationDO2DTO(third);

        List<UserVocAISituationDTO> aiReadSituationInfo = converter.userVocAISituationDOs2DTOs(Arrays.asList(first, second, third));

        for (int i = 0; i < 3; i++) {
            UserVocAISituationDTO actual = aiReadSituationInfo.get(i);
            if (Long.parseLong(actual.getId()) == 1) {
                assertThat(actual).isEqualTo(firstDTO);
                assertThat(actual.getOptions())
                        .containsExactlyInAnyOrderElementsOf(firstDTO.getOptions());
            } else if (Long.parseLong(actual.getId()) == 2) {
                assertThat(actual).isEqualTo(secondDTO);
                assertThat(actual.getOptions())
                        .containsExactlyInAnyOrderElementsOf(secondDTO.getOptions());
            } else {
                assertThat(actual).isEqualTo(thirdDTO);
                assertThat(actual.getOptions())
                        .containsExactlyInAnyOrderElementsOf(thirdDTO.getOptions());
            }

        }

    }

    @Test
    @Transactional
    @Sql(scripts = {"/test/sql/service/privilege/getUserVocAIReadRemainFreeCount.sql", "/test/sql/mapper/levelprivilege/addLevelPrivilege.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    public void getUserVocAIReadRemainFreeCount() {

        Integer userVocAIReadRemainFreeCount1 = userPrivilegeService.getUserVocAIReadRemainFreeCount(1L);
        assertThat(userVocAIReadRemainFreeCount1).isEqualTo(10);

        Integer userVocAIReadRemainFreeCount2 = userPrivilegeService.getUserVocAIReadRemainFreeCount(2L);
        assertThat(userVocAIReadRemainFreeCount2).isEqualTo(5);

        Integer userVocAIReadRemainFreeCount3 = userPrivilegeService.getUserVocAIReadRemainFreeCount(3L);
        assertThat(userVocAIReadRemainFreeCount3).isEqualTo(0);
    }


    @Resource
    UserVocBoundLogMapper userVocBoundLogMapper;
    @Test
    @Transactional
    @Sql(scripts = {"/test/sql/service/privilege/getAIReadContent.sql", "/test/sql/mapper/levelprivilege/addLevelPrivilege.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    public void getUserVocAIReadRemainContent() {

//        {
//            AIReviewReadCommand aiReviewReadCommand = new AIReviewReadCommand();
//            aiReviewReadCommand.setSituationName("教育模式");
//            aiReviewReadCommand.setOptionName("小学");
//            aiReviewReadCommand.setVocList(Arrays.asList("apple",
//                    "book",
//                    "cat",
//                    "dog",
//                    "egg",
//                    "fish",
//                    "happy",
//                    "jump",
//                    "kite",
//                    "lion",
//                    "milk",
//                    "nose",
//                    "orange",
//                    "pencil",
//                    "queen",
//                    "rabbit",
//                    "sun",
//                    "tiger",
//                    "umbrella",
//                    "water"));
//            List<AIReviewReadDTO> aiReviewReadContent = userPrivilegeService.getAIReviewReadContent(aiReviewReadCommand, 1L);
//
//            System.out.println(aiReviewReadContent);
//        }

        {

            Integer userVocAIReadRemainFreeCount = userPrivilegeService.getUserVocAIReadRemainFreeCount(1L);
            assertThat(userVocAIReadRemainFreeCount).isEqualTo(10);

            AIReviewReadCommand aiReviewReadCommand = new AIReviewReadCommand();
            aiReviewReadCommand.setSituationName("故事模式");
            aiReviewReadCommand.setOptionName("历史故事");
            aiReviewReadCommand.setVocList(Arrays.asList("forest",
                    "planet",
                    "whisper",
                    "guitar",
                    "mountain",
                    "laughter",
                    "butterfly",
                    "adventure",
                    "chocolate",
                    "rainbow",
                    "mirror",
                    "journey",
                    "dolphin",
                    "sunset",
                    "treasure",
                    "puzzle",
                    "harmony",
                    "candle",
                    "wonder",
                    "silence"));
            List<AIReviewReadDTO> aiReviewReadContent = userPrivilegeService.getAIReviewReadContent(aiReviewReadCommand, 1L);
            System.out.println(aiReviewReadContent);

            userVocAIReadRemainFreeCount = userPrivilegeService.getUserVocAIReadRemainFreeCount(1L);
            assertThat(userVocAIReadRemainFreeCount).isEqualTo(9);

            LambdaQueryWrapper<UserVocBoundStatisticsDO> userVocBoundStatisticsWrapper = new LambdaQueryWrapper<>();
            userVocBoundStatisticsWrapper.eq(UserVocBoundStatisticsDO::getUserId, 1L);
            UserVocBoundStatisticsDO userVocBoundStatisticsDO = userVocBoundStatisticsMapper.selectOne(userVocBoundStatisticsWrapper);
            assertThat(userVocBoundStatisticsDO.getAvailable()).isEqualTo(490);

            List<UserVocBoundLogDO> userVocBoundLogDOS = userVocBoundLogMapper.selectList(null);
            assertThat(userVocBoundLogDOS.size()).isEqualTo(1);
            UserVocBoundLogDO userVocBoundLogDO = new UserVocBoundLogDO();
            userVocBoundLogDO.setUserId(1L);
            userVocBoundLogDO.setCount(10);
            userVocBoundLogDO.setDescription(CommonConstant.USER_VOC_BOUND_DESCRIPTION_AI_READ);
            userVocBoundLogDO.setLogDate(LocalDate.now());
            userVocBoundLogDO.setType(CommonConstant.USER_VOC_BOUND_CHANGE_TYPE_EXCHANGE);

            assertThat(userVocBoundLogDO)
                    .isEqualTo(userVocBoundLogDOS.get(0));

        }

//        {
//
//            AIReviewReadCommand aiReviewReadCommand = new AIReviewReadCommand();
//            aiReviewReadCommand.setSituationName("对话模式");
//            aiReviewReadCommand.setOptionName("日常对话");
//            aiReviewReadCommand.setVocList(Arrays.asList( "sparkle",
//                    "whisker",
//                    "meadow",
//                    "blizzard",
//                    "compass",
//                    "trampoline",
//                    "firefly",
//                    "horizon",
//                    "watermelon",
//                    "whisper",
//                    "carousel",
//                    "tornado",
//                    "sapphire",
//                    "cinnamon",
//                    "parachute",
//                    "lighthouse",
//                    "hummingbird",
//                    "kaleidoscope",
//                    "thunderstorm",
//                    "watercolor"));
//            List<AIReviewReadDTO> aiReviewReadContent = userPrivilegeService.getAIReviewReadContent(aiReviewReadCommand, 1L);
//
//            System.out.println(aiReviewReadContent);
//        }

    }



}
