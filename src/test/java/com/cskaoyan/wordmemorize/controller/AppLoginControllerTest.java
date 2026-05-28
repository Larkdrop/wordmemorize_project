package com.cskaoyan.wordmemorize.controller;

import com.cskaoyan.wordmemorize.common.constant.CommonConstant;
import com.cskaoyan.wordmemorize.common.constant.ResultCodeEnum;
import com.cskaoyan.wordmemorize.common.result.Result;
import com.cskaoyan.wordmemorize.request.PhoneNumberLoginCommand;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import static org.assertj.core.api.Assertions.*;
@SpringBootTest
public class AppLoginControllerTest {


    @Test
    //@Sql(scripts = {"/test/sql/controller/userlogin.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    public void register() {
        // 测试注册
        RestTemplate restTemplate = new RestTemplate();

        String url = "http://localhost:8111/user/login/phone";
        PhoneNumberLoginCommand phoneNumberLoginCommand = new PhoneNumberLoginCommand();
        phoneNumberLoginCommand.setPhoneNumber("12345678901");
        //phoneNumberLoginCommand.setDeviceFinger("123456");
        phoneNumberLoginCommand.setDisplayName("邓太阿");
        Result<String> result = restTemplate.postForObject(url, phoneNumberLoginCommand, Result.class);
        System.out.println("=======" + result.getData());
    }

    @Test
    @Sql(scripts = {"/test/sql/controller/userlogin.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    public void reLogin() {
        // 测试注册
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.add(CommonConstant.APP_LOGIN_TOKEN_KEY, "eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJsb2dpblR5cGUiOiJ1c2VyIiwibG9naW5JZCI6MTg5Nzg0OTg3NTQ4NTkzNzY2NSwicm5TdHIiOiIxZm5Kb2NDSTZHaDFLS1RhU09NMG1iNE5WY29iTkJNTSJ9.wsl6hvYFp0BRML5ZdYmohkG_XQPWrxe72jCpiL_YM0Q");

        String url = "http://localhost:8111/user/login/phone";
        PhoneNumberLoginCommand phoneNumberLoginCommand = new PhoneNumberLoginCommand();
        phoneNumberLoginCommand.setPhoneNumber("12345678901");
        //phoneNumberLoginCommand.setDeviceFinger("123456");
        phoneNumberLoginCommand.setDisplayName("邓太阿");
        HttpEntity<PhoneNumberLoginCommand> httpEntity = new HttpEntity<>(phoneNumberLoginCommand,httpHeaders);


        ResponseEntity<Result> exchange = restTemplate.exchange(url, HttpMethod.POST, httpEntity, Result.class);

        //assertThat(exchange.getBody().getCode()).isEqualTo(ResultCodeEnum.USER_ALREADY_LOGIN.getCode());
    }
    @Test
    @Sql(scripts = {"/test/sql/mapper/levelprivilege/addLevel.sql", "/test/sql/mapper/levelprivilege/addLevelPrivilege.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    public void test(){

    }
}
