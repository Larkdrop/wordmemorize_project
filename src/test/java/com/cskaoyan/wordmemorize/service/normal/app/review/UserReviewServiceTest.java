package com.cskaoyan.wordmemorize.service.normal.app.review;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cskaoyan.wordmemorize.converter.ReviewConverter;
import com.cskaoyan.wordmemorize.dao.entity.*;
import com.cskaoyan.wordmemorize.dao.mapper.*;
import com.cskaoyan.wordmemorize.dto.admin.PageDTO;
import com.cskaoyan.wordmemorize.dto.app.DownLoadUserReviewDTO;
import com.cskaoyan.wordmemorize.dto.app.UserReviewStatisticsDTO;
import com.cskaoyan.wordmemorize.dto.app.UserVocRevDTO;
import com.cskaoyan.wordmemorize.request.*;
import com.cskaoyan.wordmemorize.service.UserReviewService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import static org.assertj.core.api.Assertions.*;
@SpringBootTest
public class UserReviewServiceTest {

    @Resource
    UserReviewService userReviewService;

    @Resource
    UserRevLogMapper userRevLogMapper;

    @Resource
    UserRevStatisticsMapper userRevStatisticsMapper;

    @Resource
    UserVocRevMapper userVocRevMapper;

    @Resource
    ReviewConverter reviewConverter;

    @Resource
    UserCheckinStatisticsMapper userCheckinStatisticsMapper;


    @Sql(scripts = {"/test/sql/service/review/synchronizedReviewData.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void synchronizedReviewDataNormal() throws ParseException {

        // 修改一条
        String dataStr1 = "2025-01-01 00:00:01";
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date date1 = formatter.parse(dataStr1);
        Long userId = 1L;
        UserRevLogCommand firstRevLog = new UserRevLogCommand();
        firstRevLog.setVocId(1L + "");
        firstRevLog.setTime(500L + "");
        firstRevLog.setReviewType(3);
        firstRevLog.setLastFactor(3.3);
        //firstRevLog.setUpdatedTime(date1.getTime());
        firstRevLog.setReviewDate(LocalDate.of(2025, 1, 1));

        // 插入一条
        String dataStr2 = "2025-02-01 00:00:01";
        Date date2 = formatter.parse(dataStr2);
        UserRevLogCommand secondRevLog = new UserRevLogCommand();
        secondRevLog.setUserId(userId.toString());
        secondRevLog.setVocId(1L + "");
        secondRevLog.setTime(200L + "");
        secondRevLog.setLastFactor(2.2);
        secondRevLog.setReviewType(2);
        //secondRevLog.setUpdatedTime(date2.getTime());
        secondRevLog.setReviewDate(LocalDate.of(2025, 2, 1));

        // 插入一条，修改一条
        String dataStr3 = "2025-02-02 14:00:01";
        Date date3 = formatter.parse(dataStr3);
        UserRevLogCommand thirdRevLog = new UserRevLogCommand();
        thirdRevLog.setUserId(userId.toString());
        thirdRevLog.setVocId(1L + "");
        thirdRevLog.setTime(500L + "");
        thirdRevLog.setLastFactor(1.5);
        thirdRevLog.setReviewType(3);
        //thirdRevLog.setUpdatedTime(date3.getTime());
        thirdRevLog.setReviewDate(LocalDate.of(2025, 2, 2));

        String dataStr4 = "2025-02-02 14:00:01";
        Date date4 = formatter.parse(dataStr4);
        UserRevLogCommand fourthRevLog = new UserRevLogCommand();
        fourthRevLog.setUserId(userId + "");
        fourthRevLog.setVocId(3L + "");
        fourthRevLog.setTime(600L + "");
        fourthRevLog.setLastFactor(1.5);
        fourthRevLog.setReviewType(0);
        //fourthRevLog.setUpdatedTime(date4.getTime());
        fourthRevLog.setReviewDate(LocalDate.of(2025, 2, 2));

        // 插入一个没有的日期
        String dataStr5 = "2025-01-10 14:00:01";
        Date date5 = formatter.parse(dataStr5);
        UserRevLogCommand fiveRevLog = new UserRevLogCommand();
        fiveRevLog.setUserId(userId.toString());
        fiveRevLog.setVocId(1L + "");
        fiveRevLog.setTime(600L + "");
        fiveRevLog.setLastFactor(2.2);
        fiveRevLog.setReviewType(3);
        //fiveRevLog.setUpdatedTime(date5.getTime());
        fiveRevLog.setReviewDate(LocalDate.of(2025, 1, 10));

        String dataStr6 = "2025-01-10 14:00:01";
        Date date6 = formatter.parse(dataStr6);
        UserRevLogCommand sixRevLog = new UserRevLogCommand();
        sixRevLog.setUserId(userId.toString());
        sixRevLog.setVocId(3L + "");
        sixRevLog.setTime(600L + "");
        sixRevLog.setReviewType(1);
        //sixRevLog.setUpdatedTime(date6.getTime());
        sixRevLog.setReviewDate(LocalDate.of(2025, 1, 10));

        // 插入一个全过期的
        String dataStr7 = "2025-04-01 11:00:01";
        Date date7 = formatter.parse(dataStr7);
        UserRevLogCommand sevenRevLog = new UserRevLogCommand();
        sevenRevLog.setUserId(userId.toString());
        sevenRevLog.setVocId(5L + "");
        sevenRevLog.setTime(600L + "");
        sevenRevLog.setLastFactor(3.5);
        sevenRevLog.setReviewType(0);
        //sevenRevLog.setUpdatedTime(date7.getTime());
        sevenRevLog.setReviewDate(LocalDate.of(2025, 4, 1));

        String dataStr8 = "2025-04-01 15:00:01";
        Date date8 = formatter.parse(dataStr8);
        UserRevLogCommand eightRevLog = new UserRevLogCommand();
        eightRevLog.setUserId(userId.toString());
        eightRevLog.setVocId(6L + "");
        eightRevLog.setTime(700L + "");
        eightRevLog.setReviewType(0);
        //eightRevLog.setUpdatedTime(date8.getTime());
        eightRevLog.setReviewDate(LocalDate.of(2025, 4, 1));

        UserReviewDataCommand userReviewDataCommand = new UserReviewDataCommand();
        UserReviewStatisticsCommand firstReviewStatisticsCommand = new UserReviewStatisticsCommand();
        firstReviewStatisticsCommand.setUserId(1L + "");
        firstReviewStatisticsCommand.setStudyTime(200L + "");
        firstReviewStatisticsCommand.setReviewDate(LocalDate.of(2025, 1, 1));
        firstReviewStatisticsCommand.setTotalCount(1);
        firstReviewStatisticsCommand.setVocNewCount(1);
        firstReviewStatisticsCommand.setVocReviewCount(0);
        firstReviewStatisticsCommand.setForgetCount(0);
        firstReviewStatisticsCommand.setUncertainCount(0);
        firstReviewStatisticsCommand.setKnownCount(0);
        firstReviewStatisticsCommand.setSimpleCount(0);
        //firstReviewStatisticsCommand.setUpdatedTime(System.currentTimeMillis());

        UserReviewStatisticsCommand secondReviewStatisticsCommand = new UserReviewStatisticsCommand();
        secondReviewStatisticsCommand.setUserId(1L + "");
        secondReviewStatisticsCommand.setStudyTime(200L + "");
        secondReviewStatisticsCommand.setReviewDate(LocalDate.of(2025, 2, 1));
        secondReviewStatisticsCommand.setTotalCount(1);
        secondReviewStatisticsCommand.setVocNewCount(0);
        secondReviewStatisticsCommand.setVocReviewCount(1);
        secondReviewStatisticsCommand.setForgetCount(0);
        secondReviewStatisticsCommand.setUncertainCount(0);
        secondReviewStatisticsCommand.setKnownCount(1);
        secondReviewStatisticsCommand.setSimpleCount(0);
        //secondReviewStatisticsCommand.setUpdatedTime(System.currentTimeMillis());

        UserReviewStatisticsCommand thirdReviewStatisticsCommand = new UserReviewStatisticsCommand();
        thirdReviewStatisticsCommand.setUserId(1L + "");
        thirdReviewStatisticsCommand.setStudyTime(1000L + "");
        thirdReviewStatisticsCommand.setReviewDate(LocalDate.of(2025, 2, 2));
        thirdReviewStatisticsCommand.setTotalCount(2);
        thirdReviewStatisticsCommand.setVocNewCount(0);
        thirdReviewStatisticsCommand.setVocReviewCount(2);
        thirdReviewStatisticsCommand.setForgetCount(1);
        thirdReviewStatisticsCommand.setUncertainCount(0);
        thirdReviewStatisticsCommand.setKnownCount(0);
        thirdReviewStatisticsCommand.setSimpleCount(1);
        //thirdReviewStatisticsCommand.setUpdatedTime(System.currentTimeMillis());

        UserReviewStatisticsCommand fourthReviewStatisticsCommand = new UserReviewStatisticsCommand();
        fourthReviewStatisticsCommand.setUserId(1L + "");
        fourthReviewStatisticsCommand.setStudyTime(1200L + "");
        fourthReviewStatisticsCommand.setReviewDate(LocalDate.of(2025, 1, 10));
        fourthReviewStatisticsCommand.setTotalCount(2);
        fourthReviewStatisticsCommand.setVocNewCount(1);
        fourthReviewStatisticsCommand.setVocReviewCount(1);
        fourthReviewStatisticsCommand.setForgetCount(0);
        fourthReviewStatisticsCommand.setUncertainCount(1);
        fourthReviewStatisticsCommand.setKnownCount(0);
        fourthReviewStatisticsCommand.setSimpleCount(1);
        //fourthReviewStatisticsCommand.setUpdatedTime(System.currentTimeMillis());

        UserReviewStatisticsCommand fiveReviewStatisticsCommand = new UserReviewStatisticsCommand();
        fiveReviewStatisticsCommand.setUserId(1L + "");
        fiveReviewStatisticsCommand.setStudyTime(1300L + "");
        fiveReviewStatisticsCommand.setReviewDate(LocalDate.of(2025, 4, 1));
        fiveReviewStatisticsCommand.setTotalCount(2);
        fiveReviewStatisticsCommand.setVocNewCount(1);
        fiveReviewStatisticsCommand.setVocReviewCount(1);
        fiveReviewStatisticsCommand.setForgetCount(2);
        fiveReviewStatisticsCommand.setUncertainCount(0);
        fiveReviewStatisticsCommand.setKnownCount(0);
        fiveReviewStatisticsCommand.setSimpleCount(0);
        //fiveReviewStatisticsCommand.setUpdatedTime(System.currentTimeMillis());

        List<UserReviewStatisticsCommand> userReviewStatisticsCommands
                = Arrays.asList(firstReviewStatisticsCommand, secondReviewStatisticsCommand, thirdReviewStatisticsCommand, fourthReviewStatisticsCommand, fiveReviewStatisticsCommand);
        // TODO 这里测试的时候要改
        //userReviewDataCommand.setRevStatisticsCommands(userReviewStatisticsCommands);


        Date revDate1 = formatter.parse("2025-01-01 20:00:01");
        UserVocRevCommand firstUserVocRevCommand = new UserVocRevCommand();
        firstUserVocRevCommand.setVocId(1L + "");
        firstUserVocRevCommand.setUserId(1L + "");
        //firstUserVocRevCommand.setUpdatedTime(revDate1.getTime());

        Date revDate2 = formatter.parse("2025-01-01 13:00:01");
        UserVocRevCommand secondUserVocRevCommand = new UserVocRevCommand();
        secondUserVocRevCommand.setVocId(3L + "");
        //secondUserVocRevCommand.setUpdatedTime(revDate2.getTime());

        List<UserVocRevCommand> userVocRevCommands
                = Arrays.asList(firstUserVocRevCommand, secondUserVocRevCommand);
        userReviewDataCommand.setVocRevCommands(userVocRevCommands);


        userReviewService.synchronizeUserReviewData(userReviewDataCommand, userId);

        LambdaQueryWrapper<UserRevLogDO> userRevLogQueryWrapper1 = new LambdaQueryWrapper<>();
        userRevLogQueryWrapper1.eq(UserRevLogDO::getUserId, userId)
                .eq(UserRevLogDO::getReviewDate, LocalDate.of(2025, 1, 1));
        List<UserRevLogDO> userRevLogDOs1 = userRevLogMapper.selectList(userRevLogQueryWrapper1);
        assertThat(userRevLogDOs1.size()).isEqualTo(2);

        Date parse12 = formatter.parse("2025-01-01 00:00:00");
        UserRevLogCommand userRevLogCommand11 = new UserRevLogCommand();
        userRevLogCommand11.setUserId(1L + "");
        userRevLogCommand11.setVocId(2L + "");
        userRevLogCommand11.setTime(200L + "");
        //userRevLogCommand11.setUpdatedTime(parse12.getTime());
        userRevLogCommand11.setLastFactor(2.1);
        userRevLogCommand11.setReviewDate(LocalDate.of(2025, 1, 1));
        userRevLogCommand11.setReviewType(1);
        List<UserRevLogDO> userRevLogs1 = reviewConverter.userRevLogsCommand2DOs(Arrays.asList(firstRevLog, userRevLogCommand11));
        assertThat(userRevLogDOs1).containsExactlyInAnyOrderElementsOf(userRevLogs1);

        LambdaQueryWrapper<UserRevLogDO> userRevLogQueryWrapper2 = new LambdaQueryWrapper<>();
        userRevLogQueryWrapper2.eq(UserRevLogDO::getUserId, userId)
                .eq(UserRevLogDO::getReviewDate, LocalDate.of(2025, 2, 1));
        List<UserRevLogDO> userRevLogDOs2 = userRevLogMapper.selectList(userRevLogQueryWrapper2);
        assertThat(userRevLogDOs2.size()).isEqualTo(3);

        Date parse21 = formatter.parse("2025-02-01 13:14:15");
        UserRevLogCommand userRevLogCommand21 = new UserRevLogCommand();
        userRevLogCommand21.setUserId(1L + "");
        userRevLogCommand21.setVocId(3L + "");
        userRevLogCommand21.setTime(300L + "");
        //userRevLogCommand21.setUpdatedTime(parse21.getTime());
        userRevLogCommand21.setLastFactor(null);
        userRevLogCommand21.setReviewDate(LocalDate.of(2025, 2, 1));
        userRevLogCommand21.setReviewType(2);

        Date parse22 = formatter.parse("2025-02-01 13:15:15");
        UserRevLogCommand userRevLogCommand22 = new UserRevLogCommand();
        userRevLogCommand22.setUserId(1L + "");
        userRevLogCommand22.setVocId(4L + "");
        userRevLogCommand22.setTime(700L + "");
        //userRevLogCommand22.setUpdatedTime(parse22.getTime());
        userRevLogCommand22.setReviewType(3);
        userRevLogCommand22.setLastFactor(2.2);
        userRevLogCommand22.setReviewDate(LocalDate.of(2025, 2, 1));
        List<UserRevLogDO> userRevLogs2 = reviewConverter.userRevLogsCommand2DOs(Arrays.asList(secondRevLog, userRevLogCommand21, userRevLogCommand22));
        assertThat(userRevLogDOs2).containsExactlyInAnyOrderElementsOf(userRevLogs2);


        LambdaQueryWrapper<UserRevLogDO> userRevLogQueryWrapper3 = new LambdaQueryWrapper<>();
        userRevLogQueryWrapper3.eq(UserRevLogDO::getUserId, userId)
                .eq(UserRevLogDO::getReviewDate, LocalDate.of(2025, 2, 2));
        List<UserRevLogDO> userRevLogDOs3 = userRevLogMapper.selectList(userRevLogQueryWrapper3);
        assertThat(userRevLogDOs3.size()).isEqualTo(3);

        Date parse32 = formatter.parse("2025-02-02 10:14:15");
        UserRevLogCommand userRevLogCommand32 = new UserRevLogCommand();
        userRevLogCommand32.setUserId(1L + "");
        userRevLogCommand32.setVocId(2L + "");
        userRevLogCommand32.setTime(400L + "");
        //userRevLogCommand32.setUpdatedTime(parse32.getTime());
        userRevLogCommand32.setLastFactor(2.0);
        userRevLogCommand32.setReviewDate(LocalDate.of(2025, 2, 2));
        userRevLogCommand32.setReviewType(2);

        List<UserRevLogDO> userRevLogs3 = reviewConverter.userRevLogsCommand2DOs(Arrays.asList(thirdRevLog, fourthRevLog, userRevLogCommand32));
        assertThat(userRevLogDOs3).containsOnlyOnceElementsOf(userRevLogs3);

        LambdaQueryWrapper<UserRevLogDO> userRevLogQueryWrapper4 = new LambdaQueryWrapper<>();
        userRevLogQueryWrapper4.eq(UserRevLogDO::getUserId, userId)
                .eq(UserRevLogDO::getReviewDate, LocalDate.of(2025, 1, 10));
        List<UserRevLogDO> userRevLogDOs4 = userRevLogMapper.selectList(userRevLogQueryWrapper4);
        assertThat(userRevLogDOs4.size()).isEqualTo(2);


        List<UserRevLogDO> userRevLogs4 = reviewConverter.userRevLogsCommand2DOs(Arrays.asList(fiveRevLog, sixRevLog));
        assertThat(userRevLogDOs4).containsExactlyInAnyOrderElementsOf(userRevLogs4);


        LambdaQueryWrapper<UserRevLogDO> userRevLogQueryWrapper5 = new LambdaQueryWrapper<>();
        userRevLogQueryWrapper5.eq(UserRevLogDO::getUserId, userId)
                .eq(UserRevLogDO::getReviewDate, LocalDate.of(2025, 4, 1));
        List<UserRevLogDO> userRevLogDOs5 = userRevLogMapper.selectList(userRevLogQueryWrapper5);
        assertThat(userRevLogDOs5.size()).isEqualTo(2);

        Date parse51 = formatter.parse("2025-04-01 13:14:15");
        UserRevLogCommand userRevLogCommand51 = new UserRevLogCommand();
        userRevLogCommand51.setUserId(1L + "");
        userRevLogCommand51.setVocId(5L + "");
        userRevLogCommand51.setTime(1000L + "");
        //userRevLogCommand51.setUpdatedTime(parse51.getTime());
        userRevLogCommand51.setLastFactor(null);
        userRevLogCommand51.setReviewDate(LocalDate.of(2025, 4, 1));
        userRevLogCommand51.setReviewType(2);

        Date parse52 = formatter.parse("2025-04-01 19:14:15");
        UserRevLogCommand userRevLogCommand52 = new UserRevLogCommand();
        userRevLogCommand52.setUserId(1L + "");
        userRevLogCommand52.setVocId(6L + "");
        userRevLogCommand52.setTime(1000L + "");
        //userRevLogCommand52.setUpdatedTime(parse52.getTime());
        userRevLogCommand52.setReviewType(1);
        userRevLogCommand52.setLastFactor(2.0);
        userRevLogCommand52.setReviewDate(LocalDate.of(2025, 4, 1));
        List<UserRevLogDO> userRevLogs5 = reviewConverter.userRevLogsCommand2DOs(Arrays.asList(userRevLogCommand51, userRevLogCommand52));
        assertThat(userRevLogDOs5).containsOnlyOnceElementsOf(userRevLogs5);

        UserReviewStatisticsCommand userReviewStatisticsCommand1 = new UserReviewStatisticsCommand();
        userReviewStatisticsCommand1.setUserId(1L + "");
        userReviewStatisticsCommand1.setReviewDate(LocalDate.of(2025, 1, 1));
        userReviewStatisticsCommand1.setStudyTime(700L + "");
        userReviewStatisticsCommand1.setTotalCount(2);
        userReviewStatisticsCommand1.setVocNewCount(0);
        userReviewStatisticsCommand1.setVocReviewCount(2);
        userReviewStatisticsCommand1.setForgetCount(0);
        userReviewStatisticsCommand1.setUncertainCount(1);
        userReviewStatisticsCommand1.setKnownCount(0);
        userReviewStatisticsCommand1.setSimpleCount(1);
        //userReviewStatisticsCommand1.setUpdatedTime(System.currentTimeMillis());

        UserReviewStatisticsCommand userReviewStatisticsCommand2 = new UserReviewStatisticsCommand();
        userReviewStatisticsCommand2.setUserId(1L + "");
        userReviewStatisticsCommand2.setReviewDate(LocalDate.of(2025, 2, 1));
        userReviewStatisticsCommand2.setStudyTime(1200L + "");
        userReviewStatisticsCommand2.setTotalCount(3);
        userReviewStatisticsCommand2.setVocNewCount(1);
        userReviewStatisticsCommand2.setVocReviewCount(2);
        userReviewStatisticsCommand2.setForgetCount(0);
        userReviewStatisticsCommand2.setUncertainCount(0);
        userReviewStatisticsCommand2.setKnownCount(2);
        userReviewStatisticsCommand2.setSimpleCount(1);
        //userReviewStatisticsCommand2.setUpdatedTime(System.currentTimeMillis());

        UserReviewStatisticsCommand userReviewStatisticsCommand3 = new UserReviewStatisticsCommand();
        userReviewStatisticsCommand3.setUserId(1L + "");
        userReviewStatisticsCommand3.setReviewDate(LocalDate.of(2025, 2, 2));
        userReviewStatisticsCommand3.setStudyTime(1500L + "");
        userReviewStatisticsCommand3.setTotalCount(3);
        userReviewStatisticsCommand3.setVocNewCount(0);
        userReviewStatisticsCommand3.setVocReviewCount(3);
        userReviewStatisticsCommand3.setForgetCount(1);
        userReviewStatisticsCommand3.setUncertainCount(0);
        userReviewStatisticsCommand3.setKnownCount(1);
        userReviewStatisticsCommand3.setSimpleCount(1);
        //userReviewStatisticsCommand3.setUpdatedTime(System.currentTimeMillis());

        UserReviewStatisticsCommand userReviewStatisticsCommand4 = new UserReviewStatisticsCommand();
        userReviewStatisticsCommand4.setUserId(1L + "");
        userReviewStatisticsCommand4.setReviewDate(LocalDate.of(2025, 1, 10));
        userReviewStatisticsCommand4.setStudyTime(1200L + "");
        userReviewStatisticsCommand4.setTotalCount(2);
        userReviewStatisticsCommand4.setVocNewCount(1);
        userReviewStatisticsCommand4.setVocReviewCount(1);
        userReviewStatisticsCommand4.setForgetCount(0);
        userReviewStatisticsCommand4.setUncertainCount(1);
        userReviewStatisticsCommand4.setKnownCount(0);
        userReviewStatisticsCommand4.setSimpleCount(1);
        //userReviewStatisticsCommand4.setUpdatedTime(System.currentTimeMillis());

        UserReviewStatisticsCommand userReviewStatisticsCommand5 = new UserReviewStatisticsCommand();
        userReviewStatisticsCommand5.setUserId(1L + "");
        userReviewStatisticsCommand5.setStudyTime(2000L + "");
        userReviewStatisticsCommand5.setReviewDate(LocalDate.of(2025, 4, 1));
        userReviewStatisticsCommand5.setTotalCount(2);
        userReviewStatisticsCommand5.setVocNewCount(1);
        userReviewStatisticsCommand5.setVocReviewCount(1);
        userReviewStatisticsCommand5.setForgetCount(0);
        userReviewStatisticsCommand5.setUncertainCount(1);
        userReviewStatisticsCommand5.setKnownCount(1);
        userReviewStatisticsCommand5.setSimpleCount(0);
        //userReviewStatisticsCommand5.setUpdatedTime(System.currentTimeMillis());


        List<UserReviewStatisticsCommand> userReviewStatisticsCommandsExpect
                = Arrays.asList(userReviewStatisticsCommand1, userReviewStatisticsCommand2, userReviewStatisticsCommand3, userReviewStatisticsCommand4, userReviewStatisticsCommand5);

        LambdaQueryWrapper<UserRevStatisticsDO> userRevStatisticsWrapper
                = new LambdaQueryWrapper<>();
        userRevStatisticsWrapper.eq(UserRevStatisticsDO::getUserId, userId);
        List<UserRevStatisticsDO> userRevStatisticsDOS = userRevStatisticsMapper.selectList(userRevStatisticsWrapper);
        assertThat(userRevStatisticsDOS.size()).isEqualTo(5);
        List<UserRevStatisticsDO> userRevStatisticsDOs = reviewConverter.userRevStatisticsCommands2DOs(userReviewStatisticsCommandsExpect);
        assertThat(userRevStatisticsDOS).containsExactlyInAnyOrderElementsOf(userRevStatisticsDOs);

        UserCheckinStatisticsDO userCheckinStatisticsDO = userCheckinStatisticsMapper.selectById(1L);
        assertThat(userCheckinStatisticsDO.getTotalTime()).isEqualTo(6600L);

        Date vocRevParse2 = formatter.parse("2025-01-01 22:00:00");
        UserVocRevCommand userVocRevCommand2 = new UserVocRevCommand();
        userVocRevCommand2.setUserId(1L + "");
        userVocRevCommand2.setVocId(2L + "");
        //userVocRevCommand2.setUpdatedTime(vocRevParse2.getTime());

        Date vocRevParse4 = formatter.parse("2025-01-01 09:00:00");
        UserVocRevCommand userVocRevCommand4 = new UserVocRevCommand();
        userVocRevCommand4.setUserId(1L + "");
        userVocRevCommand4.setVocId(4L + "");
        //userVocRevCommand4.setUpdatedTime(vocRevParse4.getTime());

        LambdaQueryWrapper<UserVocRevDO> userVocRevQueryWrapper = new LambdaQueryWrapper<>();
        userVocRevQueryWrapper.eq(UserVocRevDO::getUserId, userId);
        List<UserVocRevDO> userVocRevDOs = userVocRevMapper.selectList(userVocRevQueryWrapper);
        assertThat(userVocRevDOs.size()).isEqualTo(4);
        List<UserVocRevDO> userVocRevs = reviewConverter.userVocRevCommands2DOs(Arrays.asList(firstUserVocRevCommand, secondUserVocRevCommand,userVocRevCommand2, userVocRevCommand4));
        assertThat(userVocRevDOs).containsExactlyInAnyOrderElementsOf(userVocRevs);
    }


    @Sql(scripts = {"/test/sql/service/review/synchronizedReviewData.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void synchronizedReviewDataPartDuplication() {



    }

    @Sql(scripts = {"/test/sql/service/review/synchronizedReviewData.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void synchronizedReviewDataAllDuplication() {



    }

    @Sql(scripts = {"/test/sql/service/review/downloadUserReviewData.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = {"/test/sql/service/review/clean-downloadUserReviewData.sql"}, executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    //@Transactional
    @Test
    public void downloadUserReviewData() throws ParseException {


        Long userId = 1L;
        PageRequest pageRequest = new PageRequest();
        pageRequest.setPageNum(1);
        pageRequest.setCount(2);

        DownLoadUserReviewDTO downLoadUserReviewDTO
                = userReviewService.downloadUserReviewData(pageRequest, userId);

        SimpleDateFormat formatter = new SimpleDateFormat(
                "yyyy-MM-dd HH:mm:ss");

        Date parse1 = formatter.parse("2025-01-01 19:01:01");
        System.out.println("========= " + parse1);
        UserReviewStatisticsDTO firstUserReviewStatisticsDTO = new UserReviewStatisticsDTO();
        firstUserReviewStatisticsDTO.setId(1L + "");
        firstUserReviewStatisticsDTO.setUserId(userId.toString());
        firstUserReviewStatisticsDTO.setReviewDate(LocalDate.of(2025, 1, 1));

        Date parse2 = formatter.parse("2025-01-02 13:01:01");
        UserReviewStatisticsDTO secondUserReviewStatisticsDTO = new UserReviewStatisticsDTO();
        secondUserReviewStatisticsDTO.setId(2L + "");
        secondUserReviewStatisticsDTO.setUserId(userId.toString());
        secondUserReviewStatisticsDTO.setReviewDate(LocalDate.of(2025, 1, 2));

        PageDTO<UserReviewStatisticsDTO> userReviewStatisticsPage = downLoadUserReviewDTO.getUserReviewStatisticsPage();
        List<UserReviewStatisticsDTO> pageList = userReviewStatisticsPage.getPageList();
        assertThat(userReviewStatisticsPage.getTotalCount()).isEqualTo(6);
        assertThat(pageList).containsExactlyInAnyOrderElementsOf(Arrays.asList(firstUserReviewStatisticsDTO
                , secondUserReviewStatisticsDTO));

        Date parse3 = formatter.parse("2025-12-01 12:01:01");
        UserVocRevDTO firstUserRevLogDTO = new UserVocRevDTO();
        firstUserRevLogDTO.setId(1L + "");
        firstUserRevLogDTO.setUserId(1L + "");
        firstUserRevLogDTO.setVocId(1L + "");
        //firstUserRevLogDTO.setUpdatedTime(parse3.getTime());

        Date parse4 = formatter.parse("2025-01-01 19:01:01");
        UserVocRevDTO secondUserRevLogDTO = new UserVocRevDTO();
        secondUserRevLogDTO.setId(2L + "");
        secondUserRevLogDTO.setUserId(1L + "");
        //secondUserRevLogDTO.setUpdatedTime(parse4.getTime());
        secondUserRevLogDTO.setVocId(2L + "");

        PageDTO<UserVocRevDTO> userVocRevPage = downLoadUserReviewDTO.getUserVocRevPage();
        List<UserVocRevDTO> pageList1 = userVocRevPage.getPageList();
        assertThat(userVocRevPage.getTotalCount()).isEqualTo(4);
        assertThat(pageList1).containsExactlyInAnyOrderElementsOf(Arrays.asList(firstUserRevLogDTO, secondUserRevLogDTO));

    }


    @Sql(scripts = {"/test/sql/service/review/downloadUserReviewData.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = {"/test/sql/service/review/clean-downloadUserReviewData.sql"}, executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    //@Transactional
    @Test
    public void downloadUserReviewDataPartial() throws ParseException {

        long now = System.currentTimeMillis();
        SimpleDateFormat formatter = new SimpleDateFormat(
                "yyyy-MM-dd HH:mm:ss");
        Long userId = 1L;
        PageRequest pageRequest = new PageRequest();
        pageRequest.setPageNum(1);
        pageRequest.setCount(3);
        Date parse1 = formatter.parse("2025-01-03 20:01:01");
        Date parse2 = formatter.parse("2025-12-12 13:12:01");
        DownLoadUserReviewDTO downLoadUserReviewDTO
                = userReviewService.downloadUserReviewData(pageRequest, userId);


        Date parse3 = formatter.parse("2025-01-04 10:01:01");
        UserReviewStatisticsDTO firstUserReviewStatisticsDTO = new UserReviewStatisticsDTO();
        firstUserReviewStatisticsDTO.setId(4L + "");
        firstUserReviewStatisticsDTO.setUserId(userId.toString());
        firstUserReviewStatisticsDTO.setReviewDate(LocalDate.of(2025, 1, 4));

        Date parse4 = formatter.parse("2025-01-05 15:01:01");
        UserReviewStatisticsDTO secondUserReviewStatisticsDTO = new UserReviewStatisticsDTO();
        secondUserReviewStatisticsDTO.setId(5L + "");
        secondUserReviewStatisticsDTO.setUserId(userId.toString());
        secondUserReviewStatisticsDTO.setReviewDate(LocalDate.of(2025, 1, 5));

        Date parse5 = formatter.parse("2025-01-06 10:20:01");
        UserReviewStatisticsDTO thirdUserReviewStatisticsDTO = new UserReviewStatisticsDTO();
        thirdUserReviewStatisticsDTO.setId(6L + "");
        thirdUserReviewStatisticsDTO.setUserId(userId.toString());
        thirdUserReviewStatisticsDTO.setReviewDate(LocalDate.of(2025, 1, 6));

        PageDTO<UserReviewStatisticsDTO> userReviewStatisticsPage = downLoadUserReviewDTO.getUserReviewStatisticsPage();
        List<UserReviewStatisticsDTO> pageList = userReviewStatisticsPage.getPageList();
        assertThat(userReviewStatisticsPage.getTotalCount()).isEqualTo(3);
        assertThat(pageList).containsExactlyInAnyOrderElementsOf(Arrays.asList(firstUserReviewStatisticsDTO,
                secondUserReviewStatisticsDTO , thirdUserReviewStatisticsDTO));

        Date parse6 = formatter.parse("2025-12-12 19:01:01");
        UserVocRevDTO firstUserRevLogDTO = new UserVocRevDTO();
        firstUserRevLogDTO.setId(4L + "");
        firstUserRevLogDTO.setUserId(userId.toString());
        //firstUserRevLogDTO.setUpdatedTime(parse6.getTime());
        firstUserRevLogDTO.setVocId(4L + "");

        PageDTO<UserVocRevDTO> userVocRevPage = downLoadUserReviewDTO.getUserVocRevPage();
        List<UserVocRevDTO> pageList1 = userVocRevPage.getPageList();
        assertThat(userVocRevPage.getTotalCount()).isEqualTo(1);
        assertThat(pageList1).containsExactlyInAnyOrderElementsOf(Arrays.asList(firstUserRevLogDTO));


    }


    @Sql(scripts = {"/test/sql/service/review/downloadUserReviewData.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Sql(scripts = {"/test/sql/service/review/clean-downloadUserReviewData.sql"}, executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
    //@Transactional
    @Test
    public void downloadUserReviewDataNoneAndPartial() throws ParseException {
        SimpleDateFormat formatter = new SimpleDateFormat(
                "yyyy-MM-dd HH:mm:ss");
        Long userId = 1L;
        PageRequest pageRequest = new PageRequest();
        pageRequest.setPageNum(1);
        pageRequest.setCount(2);
        Date parse1 = formatter.parse("2025-12-12 19:01:01");
        Date parse2 = formatter.parse("2025-01-05 15:01:01");

        DownLoadUserReviewDTO downLoadUserReviewDTO
                = userReviewService.downloadUserReviewData(pageRequest, userId);

        Date parse3 = formatter.parse("2025-01-06 10:20:01");
        UserReviewStatisticsDTO secondUserReviewStatisticsDTO = new UserReviewStatisticsDTO();
        secondUserReviewStatisticsDTO.setId(6L + "");
        secondUserReviewStatisticsDTO.setUserId(userId.toString());
        secondUserReviewStatisticsDTO.setReviewDate(LocalDate.of(2025, 1, 6));


        PageDTO<UserReviewStatisticsDTO> userReviewStatisticsPage = downLoadUserReviewDTO.getUserReviewStatisticsPage();
        List<UserReviewStatisticsDTO> pageList = userReviewStatisticsPage.getPageList();
        assertThat(userReviewStatisticsPage.getTotalCount()).isEqualTo(1);
        assertThat(pageList).containsExactlyInAnyOrderElementsOf(Arrays.asList(secondUserReviewStatisticsDTO));


        PageDTO<UserVocRevDTO> userVocRevPage = downLoadUserReviewDTO.getUserVocRevPage();
        assertThat(userVocRevPage).isNull();

    }
}
