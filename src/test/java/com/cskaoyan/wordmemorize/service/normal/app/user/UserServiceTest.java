package com.cskaoyan.wordmemorize.service.normal.app.user;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cskaoyan.wordmemorize.sms.SmsSender;
import com.cskaoyan.wordmemorize.common.constant.CommonConstant;
import com.cskaoyan.wordmemorize.converter.UserConverter;
import com.cskaoyan.wordmemorize.dao.entity.*;
import com.cskaoyan.wordmemorize.dao.mapper.LevelPrivilegeMapper;
import com.cskaoyan.wordmemorize.dao.mapper.UserMapper;
import com.cskaoyan.wordmemorize.dao.mapper.UserRemindMapper;
import com.cskaoyan.wordmemorize.dao.mapper.UserRemindMessageMapper;
import com.cskaoyan.wordmemorize.dto.admin.LevelDTO;
import com.cskaoyan.wordmemorize.dto.admin.PageDTO;
import com.cskaoyan.wordmemorize.dto.app.*;
import com.cskaoyan.wordmemorize.request.PageRequest;
import com.cskaoyan.wordmemorize.request.UserRemindCommand;
import com.cskaoyan.wordmemorize.service.UserService;
import com.cskaoyan.wordmemorize.sms.SmsConsumer;
import com.cskaoyan.wordmemorize.sms.SmsDelayMessage;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.mockito.InOrder;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.DelayQueue;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
public class UserServiceTest {

    @Resource
    UserService userService;

    @Resource
    UserMapper userMapper;

    @Resource
    LevelPrivilegeMapper levelPrivilegeMapper;

    @Resource
    UserConverter userConverter;

    @MockBean
    SmsSender smsSender;

    @Resource
    UserRemindMessageMapper userRemindMessageMapper;

    @Resource
    UserRemindMapper userRemindMapper;

    @Sql(scripts = {"/test/sql/service/user/getUserInfo.sql", "/test/sql/mapper/levelprivilege/addLevel.sql", "/test/sql/mapper/levelprivilege/addLevelPrivilege.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void getUserInfo() {

        {
            String[] codes = {"choose:list", "current:book", "my:favorite", "review:mark:familiar", "create:my:meaning", "create:my:example", "output:excel", "book:voc:meaning", "calender:date:1"
                    , "my:favorite:bulk", "auto:sign", "calender:date:5", "review:mode:en-ch", "review:mark:familiar:bulk", "calender:date:10", "review:single:choice"
                    , "review:fill:word", "calender:date:30", "review:word:stop"};
            UserDTO userInfo = userService.getUserInfo(2L);

            assertThat(userInfo).
                    extracting("id", "levelName", "levelValue", "nickName"
                            , "thirdPartyName", "phoneNumber", "statement", "birthday", "email", "hasSignCard", "vocCountOfDay", "levelDate")
                    .doesNotContainNull();

            assertThat(userInfo.getPrivilegeCodes()).containsExactlyInAnyOrder(codes);
        }

        {
            String[] codes = {"choose:list", "current:book", "my:favorite", "review:mark:familiar", "create:my:meaning", "create:my:example", "output:excel", "book:voc:meaning", "calender:date:1"
                    , "my:favorite:bulk"};

            UserDTO userInfo = userService.getUserInfo(1L);

            assertThat(userInfo).
                    extracting("id", "levelName", "levelValue", "nickName"
                            , "thirdPartyName", "phoneNumber", "statement", "birthday", "email", "hasSignCard", "vocCountOfDay", "levelDate")
                    .doesNotContainNull();

            assertThat(userInfo.getPrivilegeCodes()).containsExactlyInAnyOrder(codes);
        }

        {
            String[] codes = {"choose:list", "current:book", "my:favorite", "review:mark:familiar", "create:my:meaning", "create:my:example", "output:excel", "book:voc:meaning", "calender:date:1"
                    , "my:favorite:bulk", "auto:sign", "calender:date:5", "review:mode:en-ch", "review:mark:familiar:bulk", "calender:date:10", "review:single:choice"
                    , "review:fill:word", "calender:date:30", "review:word:stop", "review:not:remember", "calender:date:60", "review:ai:read"};

            UserDTO userInfo = userService.getUserInfo(3L);

            assertThat(userInfo).
                    extracting("id", "levelName", "levelValue", "nickName"
                            , "thirdPartyName", "phoneNumber", "statement", "birthday", "email", "hasSignCard", "vocCountOfDay", "levelDate")
                    .doesNotContainNull();

            assertThat(userInfo.getPrivilegeCodes()).containsExactlyInAnyOrder(codes);
        }

        {
            UserDTO userInfo = userService.getUserInfo(5L);

            assertThat(userInfo).isNull();
        }

        {
            UserDTO userInfo = userService.getUserInfo(4L);

            assertThat(userInfo.getPrivilegeCodes()).isNullOrEmpty();

        }

    }
    @Sql(scripts = {"/test/sql/service/user/getUserNextDTO.sql", "/test/sql/mapper/levelprivilege/addLevel.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void getUserNextDTO() {

        {
            // 累计签到
            NextLevelDTO userNextDTO = userService.getUserNextDTO(1L);
            assertThat(userNextDTO.getRemainDays()).isEqualTo(8);
            assertThat(userNextDTO.getSignType()).isEqualTo(CommonConstant.USER_CHECKIN_TYPE_ACCUMULATE);
        }

        {
            // 连续签到和累计签到分界
            NextLevelDTO userNextDTO = userService.getUserNextDTO(2L);
            assertThat(userNextDTO.getRemainDays()).isEqualTo(1);
            assertThat(userNextDTO.getSignType()).isEqualTo(CommonConstant.USER_CHECKIN_TYPE_CONTINUOUS);
        }

        {
            // 连续签到
            NextLevelDTO userNextDTO = userService.getUserNextDTO(3L);
            assertThat(userNextDTO.getRemainDays()).isEqualTo(4);
            assertThat(userNextDTO.getSignType()).isEqualTo(CommonConstant.USER_CHECKIN_TYPE_CONTINUOUS);
        }

        {
            // 连续签到最高级
            NextLevelDTO userNextDTO = userService.getUserNextDTO(4L);
            assertThat(userNextDTO.getRemainDays()).isEqualTo(1);
            assertThat(userNextDTO.getSignType()).isEqualTo(CommonConstant.USER_CHECKIN_TYPE_ACCUMULATE);
        }

        {
            // 连续签到最高级
            NextLevelDTO userNextDTO = userService.getUserNextDTO(5L);
            assertThat(userNextDTO).isNull();
        }


    }
    //@Sql(scripts = {"/test/sql/service/user/getUserLevelInfo.sql", "/test/sql/mapper/levelprivilege/addLevel.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void getUserLevelInfo() {

        List<LevelDO> levelInfo = userMapper.getLevelInfo();

        for (int i = 0; i < levelInfo.size(); i++) {
            LevelDO levelDO = levelInfo.get(i);
            LambdaQueryWrapper<LevelPrivilegeDO> levelPrivilegeWrapper = new LambdaQueryWrapper<>();
            levelPrivilegeWrapper.eq(LevelPrivilegeDO::getLevelId, levelDO.getId());
            List<LevelPrivilegeDO> levelPrivilegeDOs = levelPrivilegeMapper.selectList(levelPrivilegeWrapper);
//            if (i == 0) {
//                assertThat(levelDO.getLevelPrivileges()).isNullOrEmpty();
//            } else {
//                assertThat(levelDO.getLevelPrivileges()).containsExactlyInAnyOrderElementsOf(levelPrivilegeDOs);
//            }
        }


        {
            DisplayUserLevelDTO userLevelInfo
                    = userService.getUserLevelInfo(1897849875485937665L);

            List<LevelDO> list = Arrays.asList(levelInfo.get(0));
            List<LevelDTO> levelDTOs = userConverter.levelDOsLevelDTOs(list);
//            assertThat(userLevelInfo.getNowLevel()).containsExactlyInAnyOrderElementsOf(levelDTOs);
        }

        {
            DisplayUserLevelDTO userLevelInfo
                    = userService.getUserLevelInfo(1L);

            List<LevelDO> list = Arrays.asList(levelInfo.get(0), levelInfo.get(1), levelInfo.get(2), levelInfo.get(3), levelInfo.get(4), levelInfo.get(5), levelInfo.get(6), levelInfo.get(7), levelInfo.get(8));
            List<LevelDTO> levelDTOs = userConverter.levelDOsLevelDTOs(list);
//            assertThat(userLevelInfo.getNowLevel()).containsExactlyInAnyOrderElementsOf(levelDTOs);
        }

        {
            DisplayUserLevelDTO userLevelInfo
                    = userService.getUserLevelInfo(3L);

            List<LevelDO> list = Arrays.asList(levelInfo.get(0), levelInfo.get(1), levelInfo.get(2), levelInfo.get(3), levelInfo.get(4), levelInfo.get(5), levelInfo.get(6)
                    , levelInfo.get(7), levelInfo.get(8), levelInfo.get(9), levelInfo.get(10), levelInfo.get(11), levelInfo.get(12), levelInfo.get(13));
            List<LevelDTO> levelDTOs = userConverter.levelDOsLevelDTOs(list);
//            assertThat(userLevelInfo.getNowLevel()).containsExactlyInAnyOrderElementsOf(levelDTOs);
        }

        {
            DisplayUserLevelDTO userLevelInfo
                    = userService.getUserLevelInfo(5L);

            List<LevelDO> list = Arrays.asList(levelInfo.get(0), levelInfo.get(1), levelInfo.get(2), levelInfo.get(3), levelInfo.get(4), levelInfo.get(5), levelInfo.get(6)
                    , levelInfo.get(7), levelInfo.get(8), levelInfo.get(9), levelInfo.get(10), levelInfo.get(11), levelInfo.get(12), levelInfo.get(13), levelInfo.get(14), levelInfo.get(15));
            List<LevelDTO> levelDTOs = userConverter.levelDOsLevelDTOs(list);
//            assertThat(userLevelInfo.getNowLevel()).containsExactlyInAnyOrderElementsOf(levelDTOs);

        }

    }

    @Resource(name = "sms-delay-queue")
    DelayQueue<SmsDelayMessage> smsQueue;

    @Sql(scripts = {"/test/sql/service/user/messageRemind.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void messageRemind() {

        /*
             1. 未签到，一周之内已发送
             2. 已签到
             3. 未签到，一周之内未发送，最近连续签到3
             4. 未签到，一周之内未发送，最近连续签到6
             5. 未签到，一周之内未发送，最近连续签到4
             6. 未签到，从未发送，最近连续签到4
             7. 未签到，从未发送，开关未打开
             8. 未签到，从未发送，连续签到<3
         */

        //doNothing().when(smsSender).sendRemindMessage(Mockito.<String>any(), Mockito.<Integer>any(), Mockito.<String>any());

        userService.messageRemind();

        //InOrder inOrder = inOrder(smsSender);
        //verify(smsSender, times(2)).sendRemindMessage(Mockito.<String>any(), Mockito.<Integer>any(), Mockito.<String>any());
        //inOrder.verify(smsSender).sendRemindMessage("洛阳", 10, "173xxxxxxxx");
        //inOrder.verify(smsSender).sendRemindMessage("徐彦兵", 0, "173xxxxxxxx");

        //LambdaQueryWrapper<UserRemindMessageDO> userRemindMessageWrapper = new LambdaQueryWrapper<>();
        //userRemindMessageWrapper.gt(UserRemindMessageDO::getId, 4L);
        //List<UserRemindMessageDO> userRemindMessageDOs
        //        = userRemindMessageMapper.selectList(userRemindMessageWrapper);

        assertThat(smsQueue.size()).isEqualTo(3);
        SmsDelayMessage poll1 = smsQueue.poll();
        assertThat(poll1).isNotNull();
        SmsDelayMessage poll2 = smsQueue.poll();
        assertThat(poll2).isNotNull();
        SmsDelayMessage poll3 = smsQueue.poll();
        assertThat(poll3).isNotNull();

        List<SmsDelayMessage> messages = Arrays.asList(poll1, poll2, poll3);

        SmsDelayMessage first = new SmsDelayMessage();
        first.setUserId(5L);
        first.setPhoneNumber("173xxxxxxxx");
        first.setRemindTime(LocalTime.of(15, 58));
        first.setVocCount(10);
        first.setUserName("洛阳");

        SmsDelayMessage second = new SmsDelayMessage();
        second.setUserId(4L);
        second.setPhoneNumber("173xxxxxxxx");
        second.setRemindTime(LocalTime.of(15, 58));
        second.setVocCount(0);
        second.setUserName("南宫仆射");

        SmsDelayMessage third = new SmsDelayMessage();
        third.setUserId(6L);
        third.setPhoneNumber("173xxxxxxxx");
        third.setRemindTime(LocalTime.of(15, 58));
        third.setVocCount(0);
        third.setUserName("徐彦兵");

        assertThat(messages).containsExactlyInAnyOrder(first, second, third);

    }

    @Resource
    SmsConsumer smsConsumer;
    @Sql(scripts = {"/test/sql/service/user/messageRemind.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = {"/test/sql/service/user/messageRemind_clean.sql"}, executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    @Transactional
    @Test
    public void messageConsume() throws InterruptedException {


        doNothing().when(smsSender).sendRemindMessage(Mockito.<String>any(), Mockito.<Integer>any(), Mockito.<String>any());

        SmsDelayMessage first = new SmsDelayMessage();
        first.setUserId(5L);
        first.setPhoneNumber("173xxxxxxxx");
        first.setRemindTime(LocalTime.of(16, 14));
        first.setVocCount(10);
        first.setUserName("洛阳");

        SmsDelayMessage second = new SmsDelayMessage();
        second.setUserId(4L);
        second.setPhoneNumber("173xxxxxxxx");
        second.setRemindTime(LocalTime.of(16, 14));
        second.setVocCount(0);
        second.setUserName("南宫仆射");

        SmsDelayMessage third = new SmsDelayMessage();
        third.setUserId(6L);
        third.setPhoneNumber("173xxxxxxxx");
        third.setRemindTime(LocalTime.of(16, 14));
        third.setVocCount(0);
        third.setUserName("徐彦兵");

        smsQueue.add(second);
        smsQueue.add(first);
        smsQueue.add(third);

        assertThat(smsQueue.size()).isEqualTo(3);

        smsConsumer.init();

        Thread.sleep(5000);

        InOrder inOrder = inOrder(smsSender);
        verify(smsSender, times(3)).sendRemindMessage(Mockito.<String>any(), Mockito.<Integer>any(), Mockito.<String>any());
        inOrder.verify(smsSender).sendRemindMessage("南宫仆射", 0, "173xxxxxxxx");
        inOrder.verify(smsSender).sendRemindMessage("徐彦兵", 0, "173xxxxxxxx");
        inOrder.verify(smsSender).sendRemindMessage("洛阳", 10, "173xxxxxxxx");

        LambdaQueryWrapper<UserRemindMessageDO> userRemindMessageWrapper = new LambdaQueryWrapper<>();
        userRemindMessageWrapper.gt(UserRemindMessageDO::getId, 7L);
        List<UserRemindMessageDO> userRemindMessageDOs
                = userRemindMessageMapper.selectList(userRemindMessageWrapper);

        assertThat(userRemindMessageDOs.size()).isEqualTo(3);
        UserRemindMessageDO firstRemind = new UserRemindMessageDO();
        firstRemind.setPhoneNumber("173xxxxxxxx");
        firstRemind.setSendDate(LocalDate.now());
        firstRemind.setUserId(4L);

        UserRemindMessageDO secondRemind = new UserRemindMessageDO();
        secondRemind.setPhoneNumber("173xxxxxxxx");
        secondRemind.setSendDate(LocalDate.now());
        secondRemind.setUserId(5L);

        UserRemindMessageDO thirdRemind = new UserRemindMessageDO();
        thirdRemind.setPhoneNumber("173xxxxxxxx");
        thirdRemind.setSendDate(LocalDate.now());
        thirdRemind.setUserId(5L);

    }


    @Sql(scripts = {"/test/sql/service/user/updateVocCountOfDay.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void updateVocCountOfDay() {

        userService.updateVocCountOfDay(1L, 101);

        UserDO userDO = userMapper.selectById(1L);
        assertThat(userDO.getVocCountOfDay()).isEqualTo(101);
        UserDO userDO1 = userMapper.selectById(2L);
        assertThat(userDO1.getVocCountOfDay()).isEqualTo(200);
    }
    @Sql(scripts = {"/test/sql/service/user/updateUserRemind.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void updateUserRemind() {
        UserRemindCommand userRemindCommand = new UserRemindCommand();
        userRemindCommand.setId(1L + "");
        userRemindCommand.setUserId(1L + "");
        userRemindCommand.setRemindTime("10:00");
        userRemindCommand.setSysStatus(1);
        userService.updateUserRemind(userRemindCommand);

        UserRemindDO userRemindDO = userConverter.userRemindCommand2DO(userRemindCommand);
        UserRemindDO actual = userRemindMapper.selectById(1L);
        userRemindDO.setId(1L);
        assertThat(actual).isEqualTo(userRemindDO);
    }


    @Sql(scripts = {"/test/sql/service/user/getUserRemind.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void getUserRemind() {

        UserRemindDTO userRemind = userService.getUserRemind(1L);

        UserRemindDTO userRemindDTO = new UserRemindDTO();
        userRemindDTO.setId(1L + "");
        userRemindDTO.setUserId(1L + "");
        userRemindDTO.setRemindTime("12:00:00");
        //userRemindDTO.setSysStatus(1);
        userRemindDTO.setMessageStatus(1);
        userRemindDTO.setMessageRemindDescription("3天及3天以上");
        assertThat(userRemind).isEqualTo(userRemindDTO);
    }
    @Sql(scripts = {"/test/sql/service/user/getUserVocBoundLog.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void getUserVocBoundLog() {


            PageRequest pageRequest = new PageRequest();
            pageRequest.setPageNum(2);
            pageRequest.setCount(2);
            PageDTO<DisplayUserVocBoundLogDTO> userVocBoundLog = userService.getUserVocBoundLog(pageRequest, 1L);
            assertThat(userVocBoundLog.getTotalCount()).isEqualTo(4);

            DisplayUserVocBoundLogDTO first = new DisplayUserVocBoundLogDTO();
            first.setId(3L + "");
            first.setUserId(1L + "");
            first.setType(2);
            first.setLogDate(LocalDate.of(2016, 1, 5));
            first.setExchangeCount(1);
            first.setDescription("签到奖励");

            DisplayUserVocBoundLogDTO second = new DisplayUserVocBoundLogDTO();
            second.setId(4L + "");
            second.setUserId(1L + "");
            second.setType(3);
            second.setLogDate(LocalDate.of(2016, 3, 1));
            second.setExchangeCount(30);
            second.setDescription("消耗30单词上限xxx");

            assertThat(userVocBoundLog.getPageList()).containsExactlyInAnyOrderElementsOf(Arrays.asList(first, second));



    }

    @Sql(scripts = {"/test/sql/service/user/getUserVocBoundStatistics.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void getUserVocBoundStatistics() {

        Long userId = 1L;
        UserVocBoundStatisticsDTO userVocBoundStatistics
                = userService.getUserVocBoundStatistics(userId);

        UserVocBoundStatisticsDTO userVocBoundStatisticsDTO = new UserVocBoundStatisticsDTO();
        userVocBoundStatisticsDTO.setUserId(userId.toString());
        userVocBoundStatisticsDTO.setFree(810);
        userVocBoundStatisticsDTO.setTotal(820);
        userVocBoundStatisticsDTO.setPay(10);
        userVocBoundStatisticsDTO.setExchange(10);
        userVocBoundStatisticsDTO.setOccupied(20);
        userVocBoundStatisticsDTO.setAvailable(790);

        assertThat(userVocBoundStatistics).isEqualTo(userVocBoundStatisticsDTO);
    }

}
