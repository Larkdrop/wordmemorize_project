package com.cskaoyan.wordmemorize.mapper;

import com.cskaoyan.wordmemorize.common.constant.CommonConstant;
import com.cskaoyan.wordmemorize.dao.mapper.LevelPrivilegeMapper;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;
import static org.assertj.core.api.Assertions.*;

@SpringBootTest
public class LevelPrivilegeMapperTest {


    @Resource
    LevelPrivilegeMapper levelMapper;


    @Test
    @Sql(scripts = {"/test/sql/mapper/levelprivilege/addCalenderUser.sql", "/test/sql/mapper/levelprivilege/addLevel.sql", "/test/sql/mapper/levelprivilege/addLevelPrivilege.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    public void getCalenderDaysByLevel() {

//        {
//            // 测试无特权
//            Integer calenderDaysByLevel
//                    = levelMapper.getCalenderDaysByLevel(1L, CommonConstant.CALENDER_PRIVILEGE_CODE_PREFIX + "%");
//
//            assertThat(calenderDaysByLevel).isNull();
//
//        }
//
//        {
//            // 测试1天
//            Integer calenderDaysByLevel
//                    = levelMapper.getCalenderDaysByLevel(2L, CommonConstant.CALENDER_PRIVILEGE_CODE_PREFIX + "%");
//
//
//            assertThat(calenderDaysByLevel).isEqualTo(1);
//        }
//
//        {
//            // 测试5天
//            Integer calenderDaysByLevel
//                    = levelMapper.getCalenderDaysByLevel(3L, CommonConstant.CALENDER_PRIVILEGE_CODE_PREFIX + "%");
//
//
//            assertThat(calenderDaysByLevel).isEqualTo(5);
//        }
//
//        {
//            // 测试10天
//            Integer calenderDaysByLevel
//                    = levelMapper.getCalenderDaysByLevel(4L, CommonConstant.CALENDER_PRIVILEGE_CODE_PREFIX + "%");
//
//
//            assertThat(calenderDaysByLevel).isEqualTo(10);
//        }
//
//        {
//            // 测试30天
//            Integer calenderDaysByLevel
//                    = levelMapper.getCalenderDaysByLevel(5L, CommonConstant.CALENDER_PRIVILEGE_CODE_PREFIX + "%");
//
//
//            assertThat(calenderDaysByLevel).isEqualTo(30);
//        }
//
//        {
//            // 测试60天
//            Integer calenderDaysByLevel
//                    = levelMapper.getCalenderDaysByLevel(6L, CommonConstant.CALENDER_PRIVILEGE_CODE_PREFIX + "%");
//
//
//            assertThat(calenderDaysByLevel).isEqualTo(60);
//        }

    }



}
