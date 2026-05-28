package com.cskaoyan.wordmemorize.mapper;


import com.cskaoyan.wordmemorize.dao.entity.EmployeeDO;
import com.cskaoyan.wordmemorize.dao.mapper.EmployeeMapper;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestTemplate;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Set;

@SpringBootTest
public class EmployeeMapperTest {

    @Resource
    EmployeeMapper employeeMapper;

    @Test
    public void testPerms() {

        EmployeeDO employeeInfo = employeeMapper.getEmployeeInfo(1858808899396358146L);
        System.out.println(employeeInfo);
    }
}
