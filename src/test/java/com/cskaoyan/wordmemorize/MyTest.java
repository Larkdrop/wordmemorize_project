package com.cskaoyan.wordmemorize;

import com.cskaoyan.wordmemorize.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class MyTest {

    @Autowired
    UserService userService;


    @Test
    public void myTest() {
        userService.messageRemind();
    }


}
