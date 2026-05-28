package com.cskaoyan.wordmemorize;

import com.cskaoyan.wordmemorize.sms.SmsSender;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class SmsTest {


    @Resource
    SmsSender sender;

    @Test
    public void testSendRemindMessage() throws Exception {
        sender.sendRemindMessage("徐凤年", 0,"17343263753");
    }

}
