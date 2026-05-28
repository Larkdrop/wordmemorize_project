package com.cskaoyan.wordmemorize.mapper;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cskaoyan.wordmemorize.dao.entity.UserVocBoundStatisticsDO;
import com.cskaoyan.wordmemorize.dao.mapper.UserVocBoundStatisticsMapper;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.*;
@SpringBootTest
public class UserVocBoundStatisticsMapperTest {

    @Resource
    UserVocBoundStatisticsMapper userVocBoundStatisticsMapper;

    @Sql(scripts = {"/test/sql/mapper/userVocBoundStatistics/common.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Test
    @Transactional
    public void rewardUserVocBound() {
        {
            // 初始化
            userVocBoundStatisticsMapper.rewardUserVocBound(1, 1L);

            LambdaQueryWrapper<UserVocBoundStatisticsDO> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(UserVocBoundStatisticsDO::getUserId, 1);
            UserVocBoundStatisticsDO userVocBoundStatisticsDO
                    = userVocBoundStatisticsMapper.selectOne(queryWrapper);

            assertThat(userVocBoundStatisticsDO.getTotal()).isEqualTo(801);
            assertThat(userVocBoundStatisticsDO.getAvailable()).isEqualTo(801);
            assertThat(userVocBoundStatisticsDO.getFree()).isEqualTo(1);
        }

        {
            // 普通情况
            userVocBoundStatisticsMapper.rewardUserVocBound(10, 2L);

            LambdaQueryWrapper<UserVocBoundStatisticsDO> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(UserVocBoundStatisticsDO::getUserId, 2);
            UserVocBoundStatisticsDO userVocBoundStatisticsDO
                    = userVocBoundStatisticsMapper.selectOne(queryWrapper);

            assertThat(userVocBoundStatisticsDO.getTotal()).isEqualTo(1330);
            assertThat(userVocBoundStatisticsDO.getAvailable()).isEqualTo(609);
            assertThat(userVocBoundStatisticsDO.getFree()).isEqualTo(30);
        }

    }
    @Sql(scripts = {"/test/sql/mapper/userVocBoundStatistics/common.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Test
    @Transactional
    public void payUserVocBound() {

        {
            // 初始化
            userVocBoundStatisticsMapper.payUserVocBound(450, 1L);

            LambdaQueryWrapper<UserVocBoundStatisticsDO> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(UserVocBoundStatisticsDO::getUserId, 1);
            UserVocBoundStatisticsDO userVocBoundStatisticsDO
                    = userVocBoundStatisticsMapper.selectOne(queryWrapper);

            assertThat(userVocBoundStatisticsDO.getTotal()).isEqualTo(1250);
            assertThat(userVocBoundStatisticsDO.getAvailable()).isEqualTo(1250);
            assertThat(userVocBoundStatisticsDO.getPay()).isEqualTo(450);
        }

        {
            // 普通情况
            userVocBoundStatisticsMapper.payUserVocBound(450, 2L);

            LambdaQueryWrapper<UserVocBoundStatisticsDO> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(UserVocBoundStatisticsDO::getUserId, 2);
            UserVocBoundStatisticsDO userVocBoundStatisticsDO
                    = userVocBoundStatisticsMapper.selectOne(queryWrapper);

            assertThat(userVocBoundStatisticsDO.getTotal()).isEqualTo(1770);
            assertThat(userVocBoundStatisticsDO.getAvailable()).isEqualTo(1049);
            assertThat(userVocBoundStatisticsDO.getPay()).isEqualTo(950);
        }


    }
    @Sql(scripts = {"/test/sql/mapper/userVocBoundStatistics/common.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Test
    @Transactional
    public void exchangeUserVocBound() {
        {
            // 初始化
            userVocBoundStatisticsMapper.exchangeUserVocBound(250, 1L);

            LambdaQueryWrapper<UserVocBoundStatisticsDO> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(UserVocBoundStatisticsDO::getUserId, 1);
            UserVocBoundStatisticsDO userVocBoundStatisticsDO
                    = userVocBoundStatisticsMapper.selectOne(queryWrapper);

            assertThat(userVocBoundStatisticsDO.getOccupied()).isEqualTo(250);
            assertThat(userVocBoundStatisticsDO.getAvailable()).isEqualTo(550);
            assertThat(userVocBoundStatisticsDO.getExchange()).isEqualTo(250);
        }

        {
            // 普通情况
            userVocBoundStatisticsMapper.exchangeUserVocBound(180, 2L);

            LambdaQueryWrapper<UserVocBoundStatisticsDO> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(UserVocBoundStatisticsDO::getUserId, 2);
            UserVocBoundStatisticsDO userVocBoundStatisticsDO
                    = userVocBoundStatisticsMapper.selectOne(queryWrapper);

            assertThat(userVocBoundStatisticsDO.getExchange()).isEqualTo(380);
            assertThat(userVocBoundStatisticsDO.getAvailable()).isEqualTo(419);
            assertThat(userVocBoundStatisticsDO.getOccupied()).isEqualTo(701);
        }
    }


    @Sql(scripts = {"/test/sql/mapper/userVocBoundStatistics/common.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Test
    @Transactional
    public void updateOccupiedUserVocBound() {
        {
            // 初始化
            userVocBoundStatisticsMapper.updateOccupiedUserVocBound(220, 1L);

            LambdaQueryWrapper<UserVocBoundStatisticsDO> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(UserVocBoundStatisticsDO::getUserId, 1);
            UserVocBoundStatisticsDO userVocBoundStatisticsDO
                    = userVocBoundStatisticsMapper.selectOne(queryWrapper);

            assertThat(userVocBoundStatisticsDO.getOccupied()).isEqualTo(220);
            assertThat(userVocBoundStatisticsDO.getAvailable()).isEqualTo(580);
        }

        {
            // 普通情况
            userVocBoundStatisticsMapper.updateOccupiedUserVocBound(180, 2L);

            LambdaQueryWrapper<UserVocBoundStatisticsDO> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(UserVocBoundStatisticsDO::getUserId, 2);
            UserVocBoundStatisticsDO userVocBoundStatisticsDO
                    = userVocBoundStatisticsMapper.selectOne(queryWrapper);

            assertThat(userVocBoundStatisticsDO.getAvailable()).isEqualTo(419);
            assertThat(userVocBoundStatisticsDO.getOccupied()).isEqualTo(701);
        }
    }

}
