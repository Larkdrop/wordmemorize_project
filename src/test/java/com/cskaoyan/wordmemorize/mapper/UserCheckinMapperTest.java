package com.cskaoyan.wordmemorize.mapper;

import com.cskaoyan.wordmemorize.dao.entity.UserCheckStickDO;
import com.cskaoyan.wordmemorize.dao.entity.UserCheckinStatisticsDO;
import com.cskaoyan.wordmemorize.dao.mapper.UserCheckinMapper;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.*;

@SpringBootTest
public class UserCheckinMapperTest {

    @Resource
    UserCheckinMapper userCheckinMapper;


    @Sql(scripts = "/test/sql/mapper/checkin/getMaxContinuousCheckinInfo.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Test
    @Transactional
    public void getMaxContinuousCheckinInfoTest() {

        // 末尾
        {
            UserCheckinStatisticsDO maxContinuousCheckinInfo
                    = userCheckinMapper.getMaxContinuousCheckinInfo(1L, null);

            assertThat(maxContinuousCheckinInfo.getMaxContinuousStartDate())
                    .isEqualTo(LocalDate.of(2020, 1, 10));
        }


        // 开头 & 两个
        {
            UserCheckinStatisticsDO maxContinuousCheckinInfo
                    = userCheckinMapper.getMaxContinuousCheckinInfo(2L, null);

            assertThat(maxContinuousCheckinInfo.getMaxContinuousStartDate())
                    .isEqualTo(LocalDate.of(2020, 5, 11));
        }

        // 中间
        {
            UserCheckinStatisticsDO maxContinuousCheckinInfo
                    = userCheckinMapper.getMaxContinuousCheckinInfo(3L, null);

            assertThat(maxContinuousCheckinInfo.getMaxContinuousStartDate())
                    .isEqualTo(LocalDate.of(2020, 5, 19));
        }


        // 最近连续签到之前
        {
            UserCheckinStatisticsDO maxContinuousCheckinInfo
                    = userCheckinMapper.getMaxContinuousCheckinInfo(4L, LocalDate.of(2020, 5, 12));

            assertThat(maxContinuousCheckinInfo.getMaxContinuousStartDate())
                    .isEqualTo(LocalDate.of(2020, 5, 21));
        }



    }


    @Sql(scripts = "/test/sql/mapper/checkin/getLatestContinuousCheckinInfo.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Test
    @Transactional
    public void getLatestContinuousCheckinInfo() {


        // 1. 开始，未从上个等级开始连续(末尾)
        {
            UserCheckinStatisticsDO latestContinuousCheckinInfo = userCheckinMapper
                    .getLatestContinuousCheckinInfo(1L, LocalDate.now());

            assertThat(latestContinuousCheckinInfo.getCurContinuousStartDate()).isEqualTo(LocalDate.of(2020, 1, 10));
            assertThat(latestContinuousCheckinInfo.getCurContinuousDays()).isEqualTo(3);

        }

        // 2. 从上个等级开始连续
        {
            UserCheckinStatisticsDO latestContinuousCheckinInfo = userCheckinMapper
                    .getLatestContinuousCheckinInfo(2L, LocalDate.now());

            assertThat(latestContinuousCheckinInfo.getCurContinuousStartDate()).isEqualTo(LocalDate.of(2020, 7, 14));
            assertThat(latestContinuousCheckinInfo.getCurContinuousDays()).isEqualTo(4);

        }

        // 3. 全部间断
        {
            UserCheckinStatisticsDO latestContinuousCheckinInfo = userCheckinMapper
                    .getLatestContinuousCheckinInfo(5L, LocalDate.now());

            assertThat(latestContinuousCheckinInfo.getCurContinuousStartDate()).isEqualTo(LocalDate.of(2020, 8, 12));
            assertThat(latestContinuousCheckinInfo.getCurContinuousDays()).isEqualTo(1);
        }

    }



    @Sql(scripts = "/test/sql/mapper/checkin/getTotalCheckinDaysFromPrevLevel.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Test
    @Transactional
    public void getTotalCheckinDaysFromPrevLevel() {

        {
            // 测试普通情况
            Integer totalCheckinDaysFromPrevLevel
                    = userCheckinMapper.getTotalCheckinDaysFromPrevLevel(1L);

            assertThat(totalCheckinDaysFromPrevLevel).isEqualTo(4);
        }

        {
            // 测试只包含部分的情况
            Integer totalCheckinDaysFromPrevLevel
                    = userCheckinMapper.getTotalCheckinDaysFromPrevLevel(2L);

            assertThat(totalCheckinDaysFromPrevLevel).isEqualTo(2);
        }

        {
            // 测试临界情况
            Integer totalCheckinDaysFromPrevLevel
                    = userCheckinMapper.getTotalCheckinDaysFromPrevLevel(3L);

            assertThat(totalCheckinDaysFromPrevLevel).isEqualTo(0);
        }

        {
            // 测试不包含的情况
            Integer totalCheckinDaysFromPrevLevel
                    = userCheckinMapper.getTotalCheckinDaysFromPrevLevel(4L);

            assertThat(totalCheckinDaysFromPrevLevel).isEqualTo(0);
        }

    }


    @Sql(scripts = "/test/sql/mapper/checkin/getStartDateByStickNo.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Test
    @Transactional
    public void getStartDateByStickNo() {

        {
            // only 1, but multiple
            LocalDate startDateByStickNo = userCheckinMapper.getStartDateByStickNo(1L, 3L);
            assertThat(startDateByStickNo).isEqualTo(LocalDate.of(2020, 1, 9));
        }

        {
            // only 1, all 1
            LocalDate startDateByStickNo = userCheckinMapper.getStartDateByStickNo(2L, 1L);
            assertThat(startDateByStickNo).isEqualTo(LocalDate.of(2019, 5, 11));
        }

        {
            // only 1, all 1, stick_no not exits
            LocalDate startDateByStickNo = userCheckinMapper.getStartDateByStickNo(2L, 100L);
            assertThat(startDateByStickNo).isNull();
        }

        {
            // multiple stick_no, multiple items
            LocalDate startDateByStickNo = userCheckinMapper.getStartDateByStickNo(3L, 2L);
            assertThat(startDateByStickNo).isEqualTo(LocalDate.of(2020, 5, 19));
        }

        {
            // multiple stick_no(cross level), multiple items
            LocalDate startDateByStickNo = userCheckinMapper.getStartDateByStickNo(4L, 1L);
            assertThat(startDateByStickNo).isEqualTo(LocalDate.of(2020, 5, 22));
        }

        {
            // multiple stick_no(cross level), multiple items(none)
            LocalDate startDateByStickNo = userCheckinMapper.getStartDateByStickNo(5L, 1L);
            assertThat(startDateByStickNo).isNull();
        }

        {


        }


    }

    @Sql(scripts = "/test/sql/mapper/checkin/getPreviousSignDate.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Test
    @Transactional
    public void getPreviousSignDate() {

        {
            // previous none
            UserCheckStickDO previousContinuousInfo = userCheckinMapper
                    .getPreviousContinuousInfo(1L, LocalDate.of(2020, 1, 9));


            assertThat(previousContinuousInfo.getCurContinuousStartDate()).isNull();
        }

        {
            // previous exists
            UserCheckStickDO previousContinuousInfo = userCheckinMapper
                    .getPreviousContinuousInfo(1L, LocalDate.of(2020, 5, 12));


            assertThat(previousContinuousInfo.getCurContinuousStartDate()).isEqualTo(LocalDate.of(2020, 2, 5));
        }

    }

    @Sql(scripts = "/test/sql/mapper/checkin/getLatestSignDateWithDays.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Test
    @Transactional
    public void getLatestSignDateWithDays() {

//        {
//            // startDate less, limit restrict
//            LocalDate latestSignDateWithDays
//                    = userCheckinMapper.getLatestSignDateWithDays(1L, 2);
//
//            assertThat(latestSignDateWithDays).isEqualTo(LocalDate.of(2010, 1, 10));
//        }
//
//        {
//            // startDate less, limit none restrict
//            LocalDate latestSignDateWithDays
//                    = userCheckinMapper.getLatestSignDateWithDays(1L, 5);
//
//            assertThat(latestSignDateWithDays).isEqualTo(LocalDate.of(2020, 1, 12));
//        }
//
//        {
//            // startDate equal max
//            LocalDate latestSignDateWithDays
//                    = userCheckinMapper.getLatestSignDateWithDays(2L, 5);
//
//            assertThat(latestSignDateWithDays).isNull();
//        }
//
//        {
//            // startDate less max, none limit
//            LocalDate latestSignDateWithDays
//                    = userCheckinMapper.getLatestSignDateWithDays(3L, null);
//
//            assertThat(latestSignDateWithDays).isEqualTo(LocalDate.of(2020, 5, 15));
//        }
    }


    @Sql(scripts = "/test/sql/mapper/checkin/getStickInfoContainsDate.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Test
    @Transactional
    public void getStickInfoContainsDate() {


        {
            // 1. 连续多天，包含中间某天
            UserCheckStickDO stickInfoContainsDate = userCheckinMapper.getStickInfoContainsDate(1L,
                    LocalDate.of(2020, 1, 12));

            assertThat(stickInfoContainsDate.getCurContinuousDays()).isEqualTo(3L);
            assertThat(stickInfoContainsDate.getCurContinuousStartDate()).isEqualTo(LocalDate.of(2020, 1, 11));
        }

        {
            // 2. 连续多天，包含末尾
            UserCheckStickDO stickInfoContainsDate = userCheckinMapper.getStickInfoContainsDate(1L,
                    LocalDate.of(2020, 1, 13));

            assertThat(stickInfoContainsDate.getCurContinuousDays()).isEqualTo(3L);
            assertThat(stickInfoContainsDate.getCurContinuousStartDate()).isEqualTo(LocalDate.of(2020, 1, 11));
        }

        {
            // 3. 连续多天，包含起始
            UserCheckStickDO stickInfoContainsDate = userCheckinMapper.getStickInfoContainsDate(1L,
                    LocalDate.of(2020, 1, 11));

            assertThat(stickInfoContainsDate.getCurContinuousDays()).isEqualTo(3L);
            assertThat(stickInfoContainsDate.getCurContinuousStartDate()).isEqualTo(LocalDate.of(2020, 1, 11));
        }

        {
            // 3. 连续1天，包含
            UserCheckStickDO stickInfoContainsDate = userCheckinMapper.getStickInfoContainsDate(2L,
                    LocalDate.of(2020, 5, 15));

            assertThat(stickInfoContainsDate.getCurContinuousDays()).isEqualTo(1L);
            assertThat(stickInfoContainsDate.getCurContinuousStartDate()).isEqualTo(LocalDate.of(2020, 5, 15));
        }

        {
            // 4. 不包含
            UserCheckStickDO stickInfoContainsDate = userCheckinMapper.getStickInfoContainsDate(2L,
                    LocalDate.of(2020, 5, 18));

            assertThat(stickInfoContainsDate.getCurContinuousDays()).isEqualTo(0L);

        }




    }




}
