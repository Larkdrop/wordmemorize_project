package com.cskaoyan.wordmemorize.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cskaoyan.wordmemorize.dao.entity.VocMeaningDO;
import com.cskaoyan.wordmemorize.dao.mapper.UserRevLogMapper;
import com.cskaoyan.wordmemorize.dao.mapper.VocMeaningMapper;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.*;
@SpringBootTest
public class UserRevLogMapperTest {

    @Resource
    UserRevLogMapper userRevLogMapper;

    @Resource
    VocMeaningMapper vocMeaningMapper;


}
