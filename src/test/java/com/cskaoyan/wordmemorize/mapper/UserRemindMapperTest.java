package com.cskaoyan.wordmemorize.mapper;

import com.cskaoyan.wordmemorize.dao.entity.UserRemindDO;
import com.cskaoyan.wordmemorize.dao.mapper.UserRemindMapper;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.*;

@SpringBootTest
public class UserRemindMapperTest {

    @Resource
    UserRemindMapper userRemindMapper;

    @Sql(scripts = {"/test/sql/mapper/userReminder/getUserRemindInfo.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Test
    @Transactional
    public void getUserRemindInfo() {

        {
            // 存在配置
            UserRemindDO userRemindInfo = userRemindMapper.getUserRemindInfo(2L);
            assertThat(userRemindInfo.getUserId()).isEqualTo(2);
            assertThat(userRemindInfo.getUserName()).isEqualTo("邓太阿");
            assertThat(userRemindInfo.getPhoneNumber()).isEqualTo("173xxxxxxxx");
            assertThat(userRemindInfo.getMessageStatus()).isEqualTo(1);
            //assertThat(userRemindInfo.getSysStatus()).isEqualTo(1);
        }

        {
            // 不存在
            UserRemindDO userRemindInfo = userRemindMapper.getUserRemindInfo(10L);
            assertThat(userRemindInfo).isNull();
        }

    }

    @Sql(scripts = {"/test/sql/mapper/userReminder/getRemindUsers.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Test
    @Transactional
    public void getRemindUsers() {
//        {
//            // 正常部分含范围
//            Page<UserRemindDO> userRemindDOPage = new Page<>(1, 2);
//            Page<UserRemindDO> remindUsers = userRemindMapper.getRemindUsers(LocalTime.of(21, 0)
//                    , LocalTime.of(21, 25), 1, userRemindDOPage);
//
//            assertThat(userRemindDOPage.getTotal()).isEqualTo(3);
//            UserRemindDO first = new UserRemindDO();
//            first.setUserId(3L);
//            first.setSysStatus(1);
//            first.setMessageStatus(1);
//            first.setMessageDescription("三天及3天以上");
//            first.setUserName("拓跋菩萨");
//            first.setPhoneNumber("173xxxxxxxx");
//            first.setRemindTime(LocalTime.of(21, 10));
//
//            UserRemindDO second = new UserRemindDO();
//            second.setUserId(6L);
//            second.setSysStatus(1);
//            second.setMessageStatus(1);
//            second.setMessageDescription("三天及3天以上");
//            second.setUserName("南宫仆射");
//            second.setPhoneNumber("173xxxxxxxx");
//            second.setRemindTime(LocalTime.of(21, 15));
//
//            UserRemindDO third = new UserRemindDO();
//            third.setUserId(7L);
//            third.setSysStatus(1);
//            third.setMessageStatus(1);
//            third.setMessageDescription("三天及3天以上");
//            third.setUserName("裴南苇");
//            third.setPhoneNumber("173xxxxxxxx");
//            third.setRemindTime(LocalTime.of(21, 20));
//
//            assertThat(Arrays.asList(first, second, third)).containsAll(remindUsers.getRecords());
//        }
//
//        {
//            // 不包含范围
//            Page<UserRemindDO> userRemindDOPage = new Page<>(1, 2);
//            Page<UserRemindDO> remindUsers = userRemindMapper.getRemindUsers(LocalTime.of(20, 0)
//                    , LocalTime.of(20, 25), 1, userRemindDOPage);
//
//            assertThat(userRemindDOPage.getTotal()).isEqualTo(0);
//        }
//
//        {
//            // 正常全部包含范围
//            Page<UserRemindDO> userRemindDOPage = new Page<>(1, 2);
//            Page<UserRemindDO> remindUsers = userRemindMapper.getRemindUsers(LocalTime.of(20, 0)
//                    , LocalTime.of(22, 25), 1, userRemindDOPage);
//
//            assertThat(userRemindDOPage.getTotal()).isEqualTo(6);
//            UserRemindDO first = new UserRemindDO();
//            first.setUserId(2L);
//            first.setSysStatus(1);
//            first.setMessageStatus(1);
//            first.setMessageDescription("三天及3天以上");
//            first.setUserName("邓太阿");
//            first.setPhoneNumber("173xxxxxxxx");
//            first.setRemindTime(LocalTime.of(21, 30));
//
//            UserRemindDO second = new UserRemindDO();
//            second.setUserId(3L);
//            second.setSysStatus(1);
//            second.setMessageStatus(1);
//            second.setMessageDescription("三天及3天以上");
//            second.setUserName("拓跋菩萨");
//            second.setPhoneNumber("173xxxxxxxx");
//            second.setRemindTime(LocalTime.of(21, 10));
//
//            UserRemindDO third = new UserRemindDO();
//            third.setUserId(4L);
//            third.setSysStatus(1);
//            third.setMessageStatus(1);
//            third.setMessageDescription("三天及3天以上");
//            third.setUserName("李淳罡");
//            third.setPhoneNumber("173xxxxxxxx");
//            third.setRemindTime(LocalTime.of(21, 30));
//
//            UserRemindDO fourth = new UserRemindDO();
//            fourth.setUserId(5L);
//            fourth.setSysStatus(1);
//            fourth.setMessageStatus(1);
//            fourth.setMessageDescription("三天及3天以上");
//            fourth.setUserName("天人");
//            fourth.setPhoneNumber("173xxxxxxxx");
//            fourth.setRemindTime(LocalTime.of(20, 59));
//
//            UserRemindDO fifth = new UserRemindDO();
//            fifth.setUserId(6L);
//            fifth.setSysStatus(1);
//            fifth.setMessageStatus(1);
//            fifth.setMessageDescription("三天及3天以上");
//            fifth.setUserName("南宫仆射");
//            fifth.setPhoneNumber("173xxxxxxxx");
//            fifth.setRemindTime(LocalTime.of(21, 15));
//
//            UserRemindDO sixth = new UserRemindDO();
//            sixth.setUserId(7L);
//            sixth.setSysStatus(1);
//            sixth.setMessageStatus(1);
//            sixth.setMessageDescription("三天及3天以上");
//            sixth.setUserName("裴南苇");
//            sixth.setPhoneNumber("173xxxxxxxx");
//            sixth.setRemindTime(LocalTime.of(21, 20));

//            assertThat(Arrays.asList(first, second, third, fourth, fifth, sixth)).containsAll(remindUsers.getRecords());
//        }

    }
}
