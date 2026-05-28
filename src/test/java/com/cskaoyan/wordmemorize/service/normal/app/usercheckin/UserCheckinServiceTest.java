package com.cskaoyan.wordmemorize.service.normal.app.usercheckin;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cskaoyan.wordmemorize.common.constant.CommonConstant;
import com.cskaoyan.wordmemorize.dao.entity.*;
import com.cskaoyan.wordmemorize.dao.mapper.*;
import com.cskaoyan.wordmemorize.dto.admin.PageDTO;
import com.cskaoyan.wordmemorize.dto.app.UserCheckinDTO;
import com.cskaoyan.wordmemorize.dto.app.UserCheckinStatisticsDTO;
import com.cskaoyan.wordmemorize.request.PageRequest;
import com.cskaoyan.wordmemorize.request.UserCheckinCommand;
import com.cskaoyan.wordmemorize.service.UserCheckinService;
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
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

@SpringBootTest
public class UserCheckinServiceTest {

    @Resource
    UserCheckinService userCheckinService;

    @Resource
    UserCheckinMapper userCheckinMapper;

    @Resource
    UserCheckinStatisticsMapper userCheckinStatisticsMapper;

    @Resource
    UserMapper userMapper;

    @Resource
    UserVocBoundLogMapper userVocBoundLogMapper;

    @Resource
    UserVocBoundStatisticsMapper userVocBoundStatisticsMapper;


    @Sql(scripts = {"/test/sql/service/checkin/synchronizedUserCheckinData.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void synchronizedUserCheckinDataNormalAccumulate() {

        // 累计签到中间
        {
            Long userId = 1L;

            UserCheckinCommand second = new UserCheckinCommand();
            second.setId(1991L + "");
            second.setUserId(userId.toString());
            second.setSignDate(LocalDate.of(2025, 3, 13));
            second.setType(1);

            UserCheckinStatisticsDTO userCheckinStatisticsDTO
                    = userCheckinService.checkin(second);

            // 测试 checkin 数据插入
            LambdaQueryWrapper<UserCheckinDO> userCheckinWrapper = new LambdaQueryWrapper<>();
            userCheckinWrapper.eq(UserCheckinDO::getUserId, userId)
                    .gt(UserCheckinDO::getId, 5);
            UserCheckinDO userCheckinDO = userCheckinMapper.selectOne(userCheckinWrapper);
            assertThat(userCheckinDO).isNotNull();
            assertThat(userCheckinDO.getStickNo()).isEqualTo(1991);


            // 测试 userVocBoundStatistics 数据更新
            UserVocBoundStatisticsDO userVocBoundStatisticsDO
                    = userVocBoundStatisticsMapper.selectById(2L);
            assertThat(userVocBoundStatisticsDO.getTotal()).isEqualTo(1321);
            assertThat(userVocBoundStatisticsDO.getAvailable()).isEqualTo(600);
            assertThat(userVocBoundStatisticsDO.getFree()).isEqualTo(21);

            List<UserVocBoundLogDO> userVocBoundLogDOs = userVocBoundLogMapper.selectList(null);
            assertThat(userVocBoundLogDOs.size()).isEqualTo(1);
            UserVocBoundLogDO firstLog = new UserVocBoundLogDO();
            firstLog.setUserId(1L);
            firstLog.setType(2);
            firstLog.setLogDate(LocalDate.of(2025, 3, 13));
            firstLog.setCount(1);
            firstLog.setDescription(CommonConstant.USER_VOC_BOUND_DESCRIPTION_CHECKIN);

            assertThat(userVocBoundLogDOs).containsExactlyInAnyOrderElementsOf(Arrays.asList(firstLog));

            // 测试用户等级
            UserDO userDO = userMapper.selectById(1L);
            assertThat(userDO.getLevelValue()).isEqualTo(6L);
            assertThat(userDO.getLevelName()).isEqualTo("LVL6");
            assertThat(userDO.getLevelDate()).isEqualTo(LocalDate.of(2025, 3, 13));

            assertThat(userCheckinStatisticsDTO.getCurContinuousDays()).isEqualTo(1);
            assertThat(userCheckinStatisticsDTO.getCurContinuousStartDate()).isEqualTo(LocalDate.of(2025, 3, 13));
            assertThat(userCheckinStatisticsDTO.getMaxContinuousDays()).isEqualTo(2);
            assertThat(userCheckinStatisticsDTO.getMaxContinuousStartDate()).isEqualTo(LocalDate.of(2019, 1, 1));
            assertThat(userCheckinStatisticsDTO.getTotalDays()).isEqualTo(6);

        }



    }

    @Sql(scripts = {"/test/sql/service/checkin/synchronizedUserCheckinData.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void synchronizedUserCheckinDataInitialAccumulate() {
        {
            Long userId = 2L;
            UserCheckinCommand first = new UserCheckinCommand();
            first.setId(1990L + "");
            first.setUserId(userId.toString());
            first.setSignDate(LocalDate.of(2025, 3, 13));
            first.setType(1);


            UserCheckinStatisticsDTO userCheckinStatisticsDTO
                    = userCheckinService.checkin(first);

            // 测试 checkin 数据插入
            LambdaQueryWrapper<UserCheckinDO> userCheckinWrapper = new LambdaQueryWrapper<>();
            userCheckinWrapper.eq(UserCheckinDO::getUserId, userId);
            List<UserCheckinDO> userCheckinDOs = userCheckinMapper.selectList(userCheckinWrapper);
            assertThat(userCheckinDOs.size()).isEqualTo(1);
            assertThat(userCheckinDOs.get(0).getStickNo()).isNotNull();

            // 测试 userVocBoundStatistics 数据更新
            UserVocBoundStatisticsDO userVocBoundStatisticsDO
                    = userVocBoundStatisticsMapper.selectById(3L);
            assertThat(userVocBoundStatisticsDO.getTotal()).isEqualTo(801);
            assertThat(userVocBoundStatisticsDO.getAvailable()).isEqualTo(801);
            assertThat(userVocBoundStatisticsDO.getFree()).isEqualTo(801);

            List<UserVocBoundLogDO> userVocBoundLogDOs = userVocBoundLogMapper.selectList(null);
            assertThat(userVocBoundLogDOs.size()).isEqualTo(1);
            UserVocBoundLogDO firstLog = new UserVocBoundLogDO();
            firstLog.setUserId(2L);
            firstLog.setType(2);
            firstLog.setLogDate(LocalDate.of(2025, 3, 13));
            firstLog.setCount(1);
            firstLog.setDescription(CommonConstant.USER_VOC_BOUND_DESCRIPTION_CHECKIN);
            assertThat(userVocBoundLogDOs).containsExactlyInAnyOrderElementsOf(Arrays.asList(firstLog));

            // 测试用户等级
            UserDO userDO = userMapper.selectById(2L);
            assertThat(userDO.getLevelValue()).isEqualTo(1L);
            assertThat(userDO.getLevelName()).isEqualTo("LVL1");
            assertThat(userDO.getLevelDate()).isEqualTo(LocalDate.of(2025, 3, 13));

            assertThat(userCheckinStatisticsDTO.getCurContinuousDays()).isEqualTo(1);
            assertThat(userCheckinStatisticsDTO.getCurContinuousStartDate()).isEqualTo(LocalDate.of(2025, 3, 13));
            assertThat(userCheckinStatisticsDTO.getMaxContinuousDays()).isEqualTo(1);
            assertThat(userCheckinStatisticsDTO.getMaxContinuousStartDate()).isEqualTo(LocalDate.of(2025, 3, 13));
            assertThat(userCheckinStatisticsDTO.getTotalDays()).isEqualTo(1);
        }
    }


    @Sql(scripts = {"/test/sql/service/checkin/synchronizedUserCheckinData.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void synchronizedUserCheckinDataNormalContinuous() {
        {
            Long userId = 3L;
            UserCheckinCommand first = new UserCheckinCommand();
            first.setId(1990L + "");
            first.setUserId(userId.toString());
            first.setSignDate(LocalDate.of(2025, 3, 13));
            first.setType(1);
            UserCheckinStatisticsDTO userCheckinStatisticsDTO
                    = userCheckinService.checkin(first);

            // 测试 checkin 数据插入
            LambdaQueryWrapper<UserCheckinDO> userCheckinWrapper = new LambdaQueryWrapper<>();
            userCheckinWrapper.eq(UserCheckinDO::getUserId, userId)
                    .gt(UserCheckinDO::getId, 112);
            List<UserCheckinDO> userCheckinDOs = userCheckinMapper.selectList(userCheckinWrapper);
            assertThat(userCheckinDOs.size()).isEqualTo(1);
            assertThat(userCheckinDOs.get(0).getStickNo()).isEqualTo(46);
            // 测试 userVocBoundStatistics 数据更新
            UserVocBoundStatisticsDO userVocBoundStatisticsDO
                    = userVocBoundStatisticsMapper.selectById(4L);
            assertThat(userVocBoundStatisticsDO.getTotal()).isEqualTo(1321);
            assertThat(userVocBoundStatisticsDO.getAvailable()).isEqualTo(600);
            assertThat(userVocBoundStatisticsDO.getFree()).isEqualTo(21);

            LambdaQueryWrapper<UserVocBoundLogDO> userVocBoundLogWrapper = new LambdaQueryWrapper<>();
            userVocBoundLogWrapper.eq(UserVocBoundLogDO::getUserId, userId);
            List<UserVocBoundLogDO> userVocBoundLogDOs = userVocBoundLogMapper.selectList(userVocBoundLogWrapper);
            assertThat(userVocBoundLogDOs.size()).isEqualTo(1);
            UserVocBoundLogDO firstLog = new UserVocBoundLogDO();
            firstLog.setUserId(3L);
            firstLog.setType(2);
            firstLog.setLogDate(LocalDate.of(2025, 3, 13));
            firstLog.setCount(1);
            firstLog.setDescription(CommonConstant.USER_VOC_BOUND_DESCRIPTION_CHECKIN);
            assertThat(userVocBoundLogDOs).containsExactlyInAnyOrderElementsOf(Arrays.asList(firstLog));

            // 测试用户等级
            UserDO userDO = userMapper.selectById(3L);
            assertThat(userDO.getLevelValue()).isEqualTo(12L);
            assertThat(userDO.getLevelName()).isEqualTo("LVL12");
            assertThat(userDO.getLevelDate()).isEqualTo(LocalDate.of(2025, 3, 13));

            assertThat(userCheckinStatisticsDTO.getCurContinuousDays()).isEqualTo(6);
            assertThat(userCheckinStatisticsDTO.getCurContinuousStartDate()).isEqualTo(LocalDate.of(2025, 3, 8));
            assertThat(userCheckinStatisticsDTO.getMaxContinuousDays()).isEqualTo(6);
            assertThat(userCheckinStatisticsDTO.getMaxContinuousStartDate()).isEqualTo(LocalDate.of(2025, 3, 8));
            assertThat(userCheckinStatisticsDTO.getTotalDays()).isEqualTo(37);

        }
    }

    @Sql(scripts = {"/test/sql/service/checkin/synchronizedUserCheckinData.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void synchronizedUserCheckinDataNormalContinuousMax() {
        {
            Long userId = 13L;
            UserCheckinCommand first = new UserCheckinCommand();
            first.setId(1990L + "");
            first.setUserId(userId.toString());
            first.setSignDate(LocalDate.of(2025, 3, 13));
            first.setType(1);

            UserCheckinStatisticsDTO userCheckinStatisticsDTO
                    = userCheckinService.checkin(first);

            // 测试 checkin 数据插入
            LambdaQueryWrapper<UserCheckinDO> userCheckinWrapper = new LambdaQueryWrapper<>();
            userCheckinWrapper.eq(UserCheckinDO::getUserId, userId)
                    .gt(UserCheckinDO::getId, 365);
            List<UserCheckinDO> userCheckinDOs = userCheckinMapper.selectList(userCheckinWrapper);
            assertThat(userCheckinDOs.size()).isEqualTo(1);
            assertThat(userCheckinDOs.get(0).getStickNo()).isEqualTo(47);
            // 测试 userVocBoundStatistics 数据更新
            UserVocBoundStatisticsDO userVocBoundStatisticsDO
                    = userVocBoundStatisticsMapper.selectById(5L);
            assertThat(userVocBoundStatisticsDO.getTotal()).isEqualTo(1321);
            assertThat(userVocBoundStatisticsDO.getAvailable()).isEqualTo(600);
            assertThat(userVocBoundStatisticsDO.getFree()).isEqualTo(21);

            LambdaQueryWrapper<UserVocBoundLogDO> userVocBoundLogWrapper = new LambdaQueryWrapper<>();
            userVocBoundLogWrapper.eq(UserVocBoundLogDO::getUserId, userId);
            List<UserVocBoundLogDO> userVocBoundLogDOs = userVocBoundLogMapper.selectList(userVocBoundLogWrapper);
            assertThat(userVocBoundLogDOs.size()).isEqualTo(1);
            UserVocBoundLogDO firstLog = new UserVocBoundLogDO();
            firstLog.setUserId(13L);
            firstLog.setType(2);
            firstLog.setLogDate(LocalDate.of(2025, 3, 13));
            firstLog.setCount(1);
            firstLog.setDescription(CommonConstant.USER_VOC_BOUND_DESCRIPTION_CHECKIN);
            assertThat(userVocBoundLogDOs).containsExactlyInAnyOrderElementsOf(Arrays.asList(firstLog));

            // 测试用户等级
            UserDO userDO = userMapper.selectById(13L);
            assertThat(userDO.getLevelValue()).isEqualTo(15L);
            assertThat(userDO.getLevelName()).isEqualTo("LVL15");
            assertThat(userDO.getLevelDate()).isEqualTo(LocalDate.of(2025, 3, 13));

            assertThat(userCheckinStatisticsDTO.getCurContinuousDays()).isEqualTo(10);
            assertThat(userCheckinStatisticsDTO.getCurContinuousStartDate()).isEqualTo(LocalDate.of(2025, 3, 4));
            assertThat(userCheckinStatisticsDTO.getMaxContinuousDays()).isEqualTo(10);
            assertThat(userCheckinStatisticsDTO.getMaxContinuousStartDate()).isEqualTo(LocalDate.of(2025, 3, 4));
            assertThat(userCheckinStatisticsDTO.getTotalDays()).isEqualTo(46);

        }
    }

//    @Sql(scripts = {"/test/sql/service/checkin/synchronizedUserCheckinData.sql", "/test/sql/mapper/levelprivilege/addLevel.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
//    @Transactional
//    @Test
//    public void synchronizedUserCheckinDataNormalContinuousCross() {
//        {
//            Long userId = 4L;
//
//            List<UserCheckinCommand> commands = new ArrayList<>();
//            LocalDate startDate = LocalDate.of(2018, 6, 2);
//
//            for (long i = 0; i < 36; i+=2) {
//                UserCheckinCommand command = new UserCheckinCommand();
//                command.setId(1893L + i);
//                // 依次选择日期
//                LocalDate date = startDate.plusDays(i + 1);
//                command.setSignDate(date);
//                command.setType(1);
//                commands.add(command);
//            }
//            UserCheckinCommand first = new UserCheckinCommand();
//            first.setId(2000L);
//            first.setSignDate(LocalDate.of(2018, 10, 21));
//            first.setType(1);
//            commands.add(first);
//
//            UserCheckinCommand second = new UserCheckinCommand();
//            second.setId(2001L);
//            second.setSignDate(LocalDate.of(2018, 10, 22));
//            second.setType(1);
//            commands.add(second);
//
//            UserCheckinCommand third = new UserCheckinCommand();
//            third.setId(2002L);
//            third.setSignDate(LocalDate.of(2018, 10, 23));
//            third.setType(1);
//            commands.add(third);
//
//            UserCheckinCommand fourth = new UserCheckinCommand();
//            fourth.setId(2003L);
//            fourth.setSignDate(LocalDate.of(2018, 10, 24));
//            fourth.setType(1);
//            commands.add(fourth);
//
//            UserCheckinCommand fifth = new UserCheckinCommand();
//            fifth.setId(2004L);
//            fifth.setSignDate(LocalDate.of(2018, 10, 25));
//            fifth.setType(1);
//            commands.add(fifth);
//
//            UserCheckinCommand sixth = new UserCheckinCommand();
//            sixth.setId(2005L);
//            sixth.setSignDate(LocalDate.of(2018, 10, 26));
//            sixth.setType(1);
//            commands.add(sixth);
//
//
//            UserCheckinStatisticsDTO userCheckinStatisticsDTO
//                    = userCheckinService.synchronizedUserCheckinData(userId, commands);
//
//            // 测试 checkin 数据插入
//            LambdaQueryWrapper<UserCheckinDO> userCheckinWrapper = new LambdaQueryWrapper<>();
//            userCheckinWrapper.eq(UserCheckinDO::getUserId, userId)
//                    .gt(UserCheckinDO::getId, 165);
//            List<UserCheckinDO> userCheckinDOs = userCheckinMapper.selectList(userCheckinWrapper);
//            assertThat(userCheckinDOs.size()).isEqualTo(24);
//            assertThat(userCheckinDOs.get(18).getStickNo())
//                    .isEqualTo(userCheckinDOs.get(19).getStickNo())
//                    .isEqualTo(userCheckinDOs.get(20).getStickNo())
//                   .isEqualTo(userCheckinDOs.get(21).getStickNo())
//                  .isEqualTo(userCheckinDOs.get(22).getStickNo())
//                 .isEqualTo(userCheckinDOs.get(23).getStickNo());
//
//
//            // 测试 userVocBoundStatistics 数据更新
//            UserVocBoundStatisticsDO userVocBoundStatisticsDO
//                    = userVocBoundStatisticsMapper.selectById(5L);
//            assertThat(userVocBoundStatisticsDO.getTotal()).isEqualTo(1344);
//            assertThat(userVocBoundStatisticsDO.getAvailable()).isEqualTo(623);
//            assertThat(userVocBoundStatisticsDO.getFree()).isEqualTo(44);
//
//            LambdaQueryWrapper<UserVocBoundLogDO> userVocBoundLogWrapper = new LambdaQueryWrapper<>();
//            userVocBoundLogWrapper.eq(UserVocBoundLogDO::getUserId, userId);
//            List<UserVocBoundLogDO> userVocBoundLogDOs = userVocBoundLogMapper.selectList(userVocBoundLogWrapper);
//            assertThat(userVocBoundLogDOs.size()).isEqualTo(24);
////            UserVocBoundLogDO firstLog = new UserVocBoundLogDO();
////            firstLog.setUserId(4L);
////            firstLog.setType(2);
////            firstLog.setLogDate(LocalDate.of(2018, 6, 3));
////            firstLog.setCount(1);
////            firstLog.setDescription(CommonConstant.USER_VOC_BOUND_CHECKIN_DESCRIPTION);
////            UserVocBoundLogDO secondLog = new UserVocBoundLogDO();
////            secondLog.setUserId(4L);
////            secondLog.setType(2);
////            secondLog.setLogDate(LocalDate.of(2018, 6, 4));
////            secondLog.setCount(1);
////            secondLog.setDescription(CommonConstant.USER_VOC_BOUND_CHECKIN_DESCRIPTION);
////            UserVocBoundLogDO thirdLog = new UserVocBoundLogDO();
////            thirdLog.setUserId(4L);
////            thirdLog.setType(2);
////            thirdLog.setLogDate(LocalDate.of(2018, 6, 5));
////            thirdLog.setCount(1);
////            thirdLog.setDescription(CommonConstant.USER_VOC_BOUND_CHECKIN_DESCRIPTION);
////            assertThat(userVocBoundLogDOs).containsExactlyInAnyOrderElementsOf(Arrays.asList(firstLog, secondLog, thirdLog));
//
//            // 测试用户等级
//            UserDO userDO = userMapper.selectById(4L);
//            assertThat(userDO.getLevelValue()).isEqualTo(12L);
//            assertThat(userDO.getLevelName()).isEqualTo("LVL12");
//            assertThat(userDO.getLevelDate()).isEqualTo(LocalDate.of(2018, 10, 26));
//
//            assertThat(userCheckinStatisticsDTO.getCurContinuousDays()).isEqualTo(6);
//            assertThat(userCheckinStatisticsDTO.getCurContinuousStartDate()).isEqualTo(LocalDate.of(2018, 10, 21));
//            assertThat(userCheckinStatisticsDTO.getMaxContinuousDays()).isEqualTo(6);
//            assertThat(userCheckinStatisticsDTO.getMaxContinuousStartDate()).isEqualTo(LocalDate.of(2018, 10, 21));
//            assertThat(userCheckinStatisticsDTO.getTotalDays()).isEqualTo(40);
//
//        }
//    }

    @Sql(scripts = {"/test/sql/service/checkin/getUserCheckinStatistics.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void getUserCheckinStatistics() {

        { // 查询初始状态
            UserCheckinStatisticsDTO userCheckinStatistics = userCheckinService.getUserCheckinStatistics(1L);
            UserCheckinStatisticsDTO userCheckinStatisticsDO = new UserCheckinStatisticsDTO();
            userCheckinStatisticsDO.setId(1L + "");
            userCheckinStatisticsDO.setUserId(1L + "");
            userCheckinStatisticsDO.setCurContinuousDays(0);
            userCheckinStatisticsDO.setMaxContinuousDays(0);
            userCheckinStatisticsDO.setTotalDays(0);
            userCheckinStatisticsDO.setTotalTime(0L + "");

            assertThat(userCheckinStatistics).isEqualTo(userCheckinStatisticsDO);

        }

        { // 查询正常
            UserCheckinStatisticsDTO userCheckinStatistics = userCheckinService.getUserCheckinStatistics(2L);
            UserCheckinStatisticsDTO userCheckinStatisticsDO = new UserCheckinStatisticsDTO();
            userCheckinStatisticsDO.setId(2L + "");
            userCheckinStatisticsDO.setUserId(2L + "");
            userCheckinStatisticsDO.setCurContinuousDays(1);
            userCheckinStatisticsDO.setMaxContinuousDays(1);
            userCheckinStatisticsDO.setTotalDays(16);
            userCheckinStatisticsDO.setTotalTime(0L + "");
            userCheckinStatisticsDO.setCurContinuousStartDate(LocalDate.of(2019, 1, 8));
            userCheckinStatisticsDO.setMaxContinuousStartDate(LocalDate.of(2019, 1, 8));

            assertThat(userCheckinStatistics).isEqualTo(userCheckinStatisticsDO);

        }

        { // 查询不存在的情况

            UserCheckinStatisticsDTO userCheckinStatistics = userCheckinService.getUserCheckinStatistics(10L);

            assertThat(userCheckinStatistics).isNull();

        }


    }

    @Sql(scripts = {"/test/sql/service/checkin/getCheckInData.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void getCheckInDataAll() throws ParseException {

        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Long userId = 1L;
        PageRequest checkinPageRequest = new PageRequest();
        checkinPageRequest.setPageNum(1);
        checkinPageRequest.setCount(2);
        PageDTO<UserCheckinDTO> checkInData = userCheckinService.getCheckInData(checkinPageRequest, userId);

        Date parse1 = formatter.parse("2025-02-10 13:12:15");
        Long downLoadCheckinTime = parse1.getTime();

        assertThat(checkInData.getTotalCount()).isEqualTo(3);

        UserCheckinDTO first = new UserCheckinDTO();
        first.setId(1L + "");
        first.setUserId(1L + "");
        first.setSignDate(LocalDate.of(2025, 1, 1));
        first.setType(1);

        UserCheckinDTO second = new UserCheckinDTO();
        second.setId(2L + "");
        second.setUserId(1L + "");
        second.setSignDate(LocalDate.of(2025, 2, 10));
        second.setType(1);

        assertThat(checkInData.getPageList()).containsExactlyInAnyOrderElementsOf(Arrays.asList(first, second));

    }

    @Sql(scripts = {"/test/sql/service/checkin/getCheckInData.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void getCheckInDataPartial() throws ParseException {

        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Long userId = 1L;
        PageRequest checkinPageRequest = new PageRequest();
        checkinPageRequest.setPageNum(1);
        checkinPageRequest.setCount(2);
        PageDTO<UserCheckinDTO> checkInData = userCheckinService.getCheckInData(checkinPageRequest, userId);

        assertThat(checkInData.getTotalCount()).isEqualTo(2);
        Date parse1 = formatter.parse("2025-02-11 14:20:20");
        Long downLoadCheckinTime = parse1.getTime();



        UserCheckinDTO first = new UserCheckinDTO();
        first.setId(2L + "");
        first.setUserId(1L + "");
        first.setSignDate(LocalDate.of(2025, 2, 10));
        first.setType(1);

        UserCheckinDTO second = new UserCheckinDTO();
        second.setId(3L + "");
        second.setUserId(1L + "");
        second.setSignDate(LocalDate.of(2025, 2, 11));
        second.setType(1);

        assertThat(checkInData.getPageList()).containsExactlyInAnyOrderElementsOf(Arrays.asList(first, second));



    }

    @Sql(scripts = {"/test/sql/service/checkin/getCheckInData.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void getCheckInDataNone() throws ParseException {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Long userId = 1L;
        PageRequest checkinPageRequest = new PageRequest();
        Date parse = formatter.parse("2025-02-11 14:20:20");
        checkinPageRequest.setPageNum(1);
        checkinPageRequest.setCount(2);

        PageDTO<UserCheckinDTO> checkInData = userCheckinService.getCheckInData(checkinPageRequest, userId);

        assertThat(checkInData).isNull();
    }

    @Sql(scripts = {"/test/sql/service/checkin/getUserContinuousCheckinInfo.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void getUserContinuousCheckinInfo() {

        {
            Long userId = 1L;
            UserCheckinStatisticsDTO userContinuousCheckinInfo
                    = userCheckinService.getUserContinuousCheckinInfo(userId);
            assertThat(userContinuousCheckinInfo.getCurContinuousDays()).isEqualTo(2);
            assertThat(userContinuousCheckinInfo.getCurContinuousStartDate()).isEqualTo(LocalDate.of(2025, 3, 12));
        }



        {
            Long userId = 2L;
            UserCheckinStatisticsDTO userContinuousCheckinInfo
                    = userCheckinService.getUserContinuousCheckinInfo(userId);
            assertThat(userContinuousCheckinInfo.getCurContinuousDays()).isEqualTo(2);
            assertThat(userContinuousCheckinInfo.getCurContinuousStartDate()).isEqualTo(LocalDate.of(2025, 3, 12));
        }

        {
            Long userId = 3L;
            UserCheckinStatisticsDTO userContinuousCheckinInfo
                    = userCheckinService.getUserContinuousCheckinInfo(userId);
            assertThat(userContinuousCheckinInfo.getCurContinuousDays()).isEqualTo(1);
            assertThat(userContinuousCheckinInfo.getCurContinuousStartDate()).isEqualTo(LocalDate.of(2025, 3, 14));
        }

        {
            Long userId = 4L;
            UserCheckinStatisticsDTO userContinuousCheckinInfo
                    = userCheckinService.getUserContinuousCheckinInfo(userId);
            assertThat(userContinuousCheckinInfo.getCurContinuousDays()).isEqualTo(0);
            assertThat(userContinuousCheckinInfo.getCurContinuousStartDate()).isNull();
        }
    }
}
