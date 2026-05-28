package com.cskaoyan.wordmemorize.mapper;

import com.cskaoyan.wordmemorize.dao.entity.UserCheckinStatisticsDO;
import com.cskaoyan.wordmemorize.dao.mapper.UserCheckinStatisticsMapper;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import static org.assertj.core.api.Assertions.*;

@SpringBootTest
public class UserCheckinStatisticsMapperTest {


    @Resource
    UserCheckinStatisticsMapper userCheckinStatisticsMapper;

    @Sql(scripts = "/test/sql/mapper/checkinstatistics/updateCheckinStatistics.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Test
    @Transactional
    public void updateCheckinStatistics() {

        {
            // 初始化状态的更新
            UserCheckinStatisticsDO userCheckinStatisticsDO = new UserCheckinStatisticsDO();
            userCheckinStatisticsDO.setId(1L);
            userCheckinStatisticsDO.setUserId(1L);

            userCheckinStatisticsDO.setCurContinuousDays(2);
            userCheckinStatisticsDO.setCurContinuousStartDate(LocalDate.of(2020, 1, 10));

            userCheckinStatisticsDO.setMaxContinuousDays(5);
            userCheckinStatisticsDO.setMaxContinuousStartDate(LocalDate.of(2021, 2, 15));
            userCheckinStatisticsMapper.updateCheckinStatistics(userCheckinStatisticsDO, 10);

            UserCheckinStatisticsDO result = userCheckinStatisticsMapper.selectById(1L);
            System.out.println(result);
            assertThat(result.getCurContinuousDays()).isEqualTo(2);
            assertThat(result.getMaxContinuousDays()).isEqualTo(5);
            assertThat(result.getCurContinuousStartDate()).isEqualTo(LocalDate.of(2020, 1, 10));
            assertThat(result.getMaxContinuousStartDate()).isEqualTo(LocalDate.of(2021, 2, 15));
            assertThat(result.getTotalDays()).isEqualTo(10);
        }

        {
            // 普通状态
            UserCheckinStatisticsDO userCheckinStatisticsDO = new UserCheckinStatisticsDO();
            userCheckinStatisticsDO.setId(2L);
            userCheckinStatisticsDO.setUserId(2L);

            userCheckinStatisticsDO.setCurContinuousDays(2);
            userCheckinStatisticsDO.setCurContinuousStartDate(LocalDate.of(2020, 1, 10));

            userCheckinStatisticsDO.setMaxContinuousDays(5);
            userCheckinStatisticsDO.setMaxContinuousStartDate(LocalDate.of(2021, 2, 15));
            userCheckinStatisticsMapper.updateCheckinStatistics(userCheckinStatisticsDO, 10);

            UserCheckinStatisticsDO result = userCheckinStatisticsMapper.selectById(1L);

            System.out.println(result);

            assertThat(result.getCurContinuousDays()).isEqualTo(2);
            assertThat(result.getMaxContinuousDays()).isEqualTo(5);
            assertThat(result.getCurContinuousStartDate()).isEqualTo(LocalDate.of(2020, 1, 10));
            assertThat(result.getMaxContinuousStartDate()).isEqualTo(LocalDate.of(2021, 2, 15));
            assertThat(result.getTotalDays()).isEqualTo(20);
        }


    }



}
