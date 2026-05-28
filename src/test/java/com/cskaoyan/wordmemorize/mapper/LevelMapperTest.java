package com.cskaoyan.wordmemorize.mapper;

import com.cskaoyan.wordmemorize.dao.entity.LevelDO;
import com.cskaoyan.wordmemorize.dao.mapper.LevelMapper;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.*;
@SpringBootTest
public class LevelMapperTest {


    @Resource
    LevelMapper levelMapper;

    @Test
    @Sql(scripts = {"/test/sql/mapper/levelprivilege/addLevel.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    public void nextLevel() {

        {
            LevelDO nextLevel = levelMapper.getLevel(2, 7);
            assertThat(nextLevel.getLevelValue()).isEqualTo(7);
        }

        {
            LevelDO nextLevel = levelMapper.getLevel(2, 0);
            assertThat(nextLevel.getLevelValue()).isEqualTo(0);
        }

        {
            LevelDO nextLevel = levelMapper.getLevel(1, 180);
            assertThat(nextLevel.getLevelValue()).isEqualTo(14);
        }

        {
            LevelDO nextLevel = levelMapper.getLevel(1, 218);
            assertThat(nextLevel.getLevelValue()).isEqualTo(15);
        }


    }


}
