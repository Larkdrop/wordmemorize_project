package com.cskaoyan.wordmemorize.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cskaoyan.wordmemorize.dao.entity.LevelDO;
import com.cskaoyan.wordmemorize.dao.entity.LevelPrivilegeDO;
import com.cskaoyan.wordmemorize.dao.entity.UserDO;
import com.cskaoyan.wordmemorize.dao.mapper.LevelMapper;
import com.cskaoyan.wordmemorize.dao.mapper.LevelPrivilegeMapper;
import com.cskaoyan.wordmemorize.dao.mapper.UserMapper;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.assertj.core.api.Assertions.*;
@SpringBootTest
public class UserMapperTest {


    @Resource
    UserMapper userMapper;

    @Resource
    LevelMapper levelMapper;

    @Resource
    LevelPrivilegeMapper levelPrivilegeMapper;

    @Sql(scripts = {"/test/sql/mapper/user/getUserInfo.sql", "/test/sql/mapper/levelprivilege/addLevel.sql", "/test/sql/mapper/levelprivilege/addLevelPrivilege.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Test
    @Transactional
    public void getUserInfo() {
        {
            // 中间等级
            UserDO userInfo = userMapper.getUserInfo(1L);

            assertThat(userInfo).
                    extracting("id", "levelName", "levelValue", "nickName"
                            , "thirdPartyName", "phoneNumber", "statement", "birthday", "email", "hasSignCard", "vocCountOfDay", "levelDate")
                    .doesNotContainNull();

            String[] codes = {"choose:list", "current:book", "my:favorite", "review:mark:familiar", "create:my:meaning", "create:my:example", "output:excel", "book:voc:meaning", "calender:date:1"
                    , "my:favorite:bulk", "auto:sign", "calender:date:5", "review:mode:en-ch"};

            assertThat(userInfo.getPrivilegeCodes()).containsExactlyInAnyOrder(codes);
        }

        {
            // 0
            UserDO userInfo = userMapper.getUserInfo(2L);


            assertThat(userInfo).isNull();

        }

        {
            // 最高等级
            UserDO userInfo = userMapper.getUserInfo(3L);


            String[] allCodes = {"choose:list", "current:book", "my:favorite", "review:mark:familiar", "create:my:meaning", "create:my:example", "output:excel", "book:voc:meaning", "calender:date:1"
                    , "my:favorite:bulk", "auto:sign", "calender:date:5", "review:mode:en-ch", "review:mark:familiar:bulk", "calender:date:10"
                    , "review:single:choice", "review:fill:word", "calender:date:30", "review:word:stop", "review:not:remember", "calender:date:60", "review:ai:read"};
            assertThat(userInfo.getPrivilegeCodes()).containsExactlyInAnyOrder(allCodes);


        }

    }

    @Sql(scripts = {"/test/sql/mapper/user/getNextLevelInfo.sql", "/test/sql/mapper/levelprivilege/addLevel.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Test
    @Transactional
    public void getNextLevelInfo() {

        // 正常等级
        {
            LevelDO nextLevelInfo = userMapper.getNextLevelInfo(4L);

            assertThat(nextLevelInfo.getLevelValue()).isEqualTo(6);
            assertThat(nextLevelInfo.getCheckInDays()).isEqualTo(6);
            assertThat(nextLevelInfo.getCheckInType()).isEqualTo(2);
        }

        // 正常等级(10 分界)
        {
            LevelDO nextLevelInfo = userMapper.getNextLevelInfo(1L);

            assertThat(nextLevelInfo.getLevelValue()).isEqualTo(11);
            assertThat(nextLevelInfo.getCheckInDays()).isEqualTo(60);
            assertThat(nextLevelInfo.getCheckInType()).isEqualTo(1);
        }

        // 0
        {
            LevelDO nextLevelInfo = userMapper.getNextLevelInfo(2L);

            assertThat(nextLevelInfo.getLevelValue()).isEqualTo(1);
            assertThat(nextLevelInfo.getCheckInDays()).isEqualTo(1);
            assertThat(nextLevelInfo.getCheckInType()).isEqualTo(2);
        }

        // 15
        {
            LevelDO nextLevelInfo = userMapper.getNextLevelInfo(3L);
            assertThat(nextLevelInfo).isNull();
        }
    }

    //@Sql(scripts = {"/test/sql/mapper/levelprivilege/addLevel.sql", "/test/sql/mapper/levelprivilege/addLevelPrivilege.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Test
    @Transactional
    public void getLevelInfo() {
        List<LevelDO> levelInfo = userMapper.getLevelInfo();


        List<LevelDO> levelDOs = levelMapper.selectList(null);

        assertThat(levelInfo).containsExactlyInAnyOrderElementsOf(levelDOs);



        for (int i = 0; i < levelInfo.size(); i++) {
            LevelDO levelDO = levelInfo.get(i);
            LambdaQueryWrapper<LevelPrivilegeDO> levelPrivilegeWrapper = new LambdaQueryWrapper<>();
            levelPrivilegeWrapper.eq(LevelPrivilegeDO::getLevelId, levelDO.getId());
            List<LevelPrivilegeDO> levelPrivilegeDOs = levelPrivilegeMapper.selectList(levelPrivilegeWrapper);
            if (i == 0) {
                assertThat(levelDO.getLevelPrivileges()).isNullOrEmpty();
            } else {
                assertThat(levelDO.getLevelPrivileges()).containsExactlyInAnyOrderElementsOf(levelPrivilegeDOs);
            }

        }

    }



}
