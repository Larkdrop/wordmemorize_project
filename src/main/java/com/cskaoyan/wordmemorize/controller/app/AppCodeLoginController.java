package com.cskaoyan.wordmemorize.controller.app;

import com.cskaoyan.wordmemorize.common.constant.ResultCodeEnum;
import com.cskaoyan.wordmemorize.common.exception.BusinessException;
import com.cskaoyan.wordmemorize.common.result.Result;
import com.cskaoyan.wordmemorize.common.util.AppCodeLoginRedisKeyUtil;
import com.cskaoyan.wordmemorize.common.util.IpUtil;
import com.cskaoyan.wordmemorize.common.util.RegexUtil;
import com.cskaoyan.wordmemorize.dto.app.AppLoginDTO;
import com.cskaoyan.wordmemorize.request.PhoneCodeLoginCommand;
import com.cskaoyan.wordmemorize.request.SendLoginCodeCommand;
import com.cskaoyan.wordmemorize.service.LoginService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

@Tag(name = "移动端验证码登录扩展")
@RestController
@RequestMapping("app/auth/code")
public class AppCodeLoginController {

    private static final long CODE_TTL_MINUTES = 5L;
    private static final long SEND_COOLDOWN_SECONDS = 60L;

    @Resource
    private StringRedisTemplate stringRedisTemplate;

    @Resource
    private LoginService loginService;

    @Operation(summary = "发送登录验证码")
    @PostMapping("send")
    public Result<Map<String, Object>> sendCode(@RequestBody SendLoginCodeCommand command) {
        String phoneNumber = normalizePhone(command.getPhoneNumber());
        String cooldownKey = AppCodeLoginRedisKeyUtil.buildCooldownKey(phoneNumber);
        Boolean canSend = stringRedisTemplate.opsForValue()
                .setIfAbsent(cooldownKey, "1", SEND_COOLDOWN_SECONDS, TimeUnit.SECONDS);
        if (Boolean.FALSE.equals(canSend)) {
            throw new BusinessException("验证码发送过于频繁，请稍后再试", ResultCodeEnum.PARAM_ERROR.getCode());
        }

        String code = String.format("%06d", ThreadLocalRandom.current().nextInt(1000000));
        stringRedisTemplate.opsForValue().set(
                AppCodeLoginRedisKeyUtil.buildCodeKey(phoneNumber),
                code,
                CODE_TTL_MINUTES,
                TimeUnit.MINUTES
        );

        Map<String, Object> data = new HashMap<>();
        data.put("phoneNumber", phoneNumber);
        data.put("expireSeconds", CODE_TTL_MINUTES * 60);
        data.put("code", code);
        return Result.ok(data).message("验证码已生成并写入Redis");
    }

    @Operation(summary = "手机号验证码登录")
    @PostMapping("login")
    public Result<AppLoginDTO> login(@RequestBody PhoneCodeLoginCommand command, HttpServletRequest request) {
        String phoneNumber = normalizePhone(command.getPhoneNumber());
        if (!StringUtils.hasText(command.getCode())) {
            throw new BusinessException("验证码不能为空", ResultCodeEnum.PARAM_ERROR.getCode());
        }

        String codeKey = AppCodeLoginRedisKeyUtil.buildCodeKey(phoneNumber);
        String cachedCode = stringRedisTemplate.opsForValue().get(codeKey);
        if (!StringUtils.hasText(cachedCode)) {
            throw new BusinessException("验证码不存在或已过期", ResultCodeEnum.PARAM_ERROR.getCode());
        }
        if (!cachedCode.equals(command.getCode().trim())) {
            throw new BusinessException("验证码错误", ResultCodeEnum.PARAM_ERROR.getCode());
        }
        stringRedisTemplate.delete(codeKey);

        String ipAddr = IpUtil.getIpAddr(request);
        AppLoginDTO loginDTO = loginService.phoneCodeLogin(command, phoneNumber, ipAddr);
        return Result.ok(loginDTO);
    }

    private String normalizePhone(String phoneNumber) {
        if (!StringUtils.hasText(phoneNumber)) {
            throw new BusinessException("手机号不能为空", ResultCodeEnum.PARAM_ERROR.getCode());
        }
        String normalized = phoneNumber.trim();
        if (!RegexUtil.isMobileSimple(normalized)) {
            throw new BusinessException("手机号格式不正确", ResultCodeEnum.PARAM_ERROR.getCode());
        }
        return normalized;
    }
}
