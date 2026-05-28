package com.cskaoyan.wordmemorize;

import com.alibaba.fastjson.JSON;
import com.cskaoyan.wordmemorize.dao.entity.UserRemindDO;
import com.cskaoyan.wordmemorize.dao.mapper.UserMapper;
import com.cskaoyan.wordmemorize.dao.mapper.UserRemindMapper;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.expression.Expression;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;

@SpringBootTest
public class ConfigTest {


    @Resource
    UserRemindMapper mapper;


    @Test
    public void testRemindConfigGenerate() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("description", "三天及3天以上");
        map.put("expr", "#days >= 3 && #span > 5");
        String jsonString = JSON.toJSONString(map);
        System.out.println(jsonString);
    }

    @Test
    public void testRemindConfig() {
        Long userId = 1L;
        UserRemindDO userRemindInfo = mapper.getUserRemindInfo(userId);
        System.out.println("aaa");
    }

    @Test
    public void testExpression() {
        SpelExpressionParser spelExpressionParser = new SpelExpressionParser();
        Expression expression = spelExpressionParser.parseExpression("#days >= 3 && #span > 5");
        StandardEvaluationContext standardEvaluationContext = new StandardEvaluationContext();
        standardEvaluationContext.setVariable("days", 3);
        standardEvaluationContext.setVariable("span", 6);

        boolean value = (boolean) expression.getValue(standardEvaluationContext);
        System.out.println(value);

    }

    @Test
    public void testTime() {
        LocalTime now = LocalTime.now();
        String format = now.format(DateTimeFormatter.ofPattern("HH:mm"));
        System.out.println("===" + format);
    }
}
