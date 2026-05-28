package com.cskaoyan.wordmemorize.service.impl;

import cn.dev33.satoken.session.SaSession;
import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cskaoyan.wordmemorize.auth.StpKit;
import com.cskaoyan.wordmemorize.common.constant.CommonConstant;
import com.cskaoyan.wordmemorize.common.constant.UserVocBoundEnum;
import com.cskaoyan.wordmemorize.dao.entity.UserCheckinStatisticsDO;
import com.cskaoyan.wordmemorize.dao.entity.UserDO;
import com.cskaoyan.wordmemorize.dao.entity.UserRemindDO;
import com.cskaoyan.wordmemorize.dao.entity.UserVocBoundLogDO;
import com.cskaoyan.wordmemorize.dao.entity.UserVocBoundStatisticsDO;
import com.cskaoyan.wordmemorize.dao.mapper.UserCheckinStatisticsMapper;
import com.cskaoyan.wordmemorize.dao.mapper.UserMapper;
import com.cskaoyan.wordmemorize.dao.mapper.UserRemindMapper;
import com.cskaoyan.wordmemorize.dao.mapper.UserVocBoundLogMapper;
import com.cskaoyan.wordmemorize.dao.mapper.UserVocBoundStatisticsMapper;
import com.cskaoyan.wordmemorize.dto.app.AppLoginDTO;
import com.cskaoyan.wordmemorize.dto.app.UserDTO;
import com.cskaoyan.wordmemorize.request.PhoneCodeLoginCommand;
import com.cskaoyan.wordmemorize.request.PhoneNumberLoginCommand;
import com.cskaoyan.wordmemorize.service.LoginService;
import com.cskaoyan.wordmemorize.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Service
public class LoginServiceImpl implements LoginService {

    @Resource
    private UserMapper userMapper;

    @Resource
    private UserVocBoundStatisticsMapper userVocBoundStatisticsMapper;

    @Resource
    private UserCheckinStatisticsMapper userCheckinStatisticsMapper;

    @Resource
    private UserRemindMapper userRemindMapper;

    @Resource
    private UserVocBoundLogMapper userVocBoundLogMapper;

    @Resource
    private UserService userService;

    @Override
    public AppLoginDTO phoneNumberLogin(PhoneNumberLoginCommand command, String ipAddr) {
        return doLoginOrRegister(
                command.getPhoneNumber(),
                command.getDisplayName(),
                command.getPhotoUrl(),
                command.getEmail(),
                ipAddr
        );
    }

    @Override
    public AppLoginDTO phoneCodeLogin(PhoneCodeLoginCommand command, String phoneNumber, String ipAddr) {
        return doLoginOrRegister(
                phoneNumber,
                command.getDisplayName(),
                command.getPhotoUrl(),
                command.getEmail(),
                ipAddr
        );
    }

    private AppLoginDTO doLoginOrRegister(String phoneNumber, String displayName, String photoUrl, String email, String ipAddr) {
        LambdaQueryWrapper<UserDO> userPhoneWrapper = new LambdaQueryWrapper<>();
        userPhoneWrapper.eq(UserDO::getPhoneNumber, phoneNumber)
                .select(UserDO::getId);
        UserDO userDO = userMapper.selectOne(userPhoneWrapper);

        boolean isFirst = false;
        if (userDO == null) {
            isFirst = true;
            userDO = UserDO.builder()
                    .thirdPartyName(displayName)
                    .email(email)
                    .headImg(photoUrl)
                    .phoneNumber(phoneNumber)
                    .lastLoginIp(ipAddr)
                    .nickName(getName())
                    .lastLoginTime(LocalDateTime.now())
                    .levelName(CommonConstant.REGISTER_LEVEL_NAME)
                    .levelValue(CommonConstant.REGISTER_LEVEL_VALUE)
                    .levelDate(LocalDate.now())
                    .hasSignCard(0)
                    .vocCountOfDay(CommonConstant.REGISTER_VOC_OF_DAY)
                    .build();
            userMapper.insert(userDO);

            UserVocBoundStatisticsDO userVocBoundStatisticsDO = UserVocBoundStatisticsDO.builder()
                    .userId(userDO.getId())
                    .total(CommonConstant.REGISTER_VOC_BOUND)
                    .available(CommonConstant.REGISTER_VOC_BOUND)
                    .pay(0)
                    .free(0)
                    .occupied(0)
                    .exchange(0)
                    .build();
            userVocBoundStatisticsMapper.insert(userVocBoundStatisticsDO);

            UserCheckinStatisticsDO userCheckinStatisticsDO = UserCheckinStatisticsDO.builder()
                    .userId(userDO.getId())
                    .totalDays(0)
                    .curContinuousDays(0)
                    .maxContinuousDays(0)
                    .totalTime(0L)
                    .build();
            userCheckinStatisticsMapper.insert(userCheckinStatisticsDO);

            UserRemindDO userRemindDO = UserRemindDO.builder()
                    .phoneNumber(userDO.getPhoneNumber())
                    .userId(userDO.getId())
                    .userName(userDO.getNickName())
                    .messageStatus(CommonConstant.DEFAULT_REMIND_MESSAGE_STATUS)
                    .remindTime(LocalTime.parse(CommonConstant.DEFAULT_REMIND_TIME))
                    .build();
            userRemindMapper.insert(userRemindDO);

            UserVocBoundLogDO userVocBoundLogDO = UserVocBoundLogDO.builder()
                    .logDate(LocalDate.now())
                    .userId(userDO.getId())
                    .count(CommonConstant.REGISTER_VOC_BOUND)
                    .type(UserVocBoundEnum.USER_VOC_BOUND_LOG_REGISTER.getValue())
                    .description(UserVocBoundEnum.USER_VOC_BOUND_LOG_REGISTER.getDescription())
                    .build();
            userVocBoundLogMapper.insert(userVocBoundLogDO);
        }

        StpKit.USER.login(userDO.getId());
        SaSession session = StpKit.USER.getSession();
        UserDTO userInfo = userService.getUserInfo(userDO.getId());
        session.set(CommonConstant.LOGIN_USER_INFO, userInfo);

        userDO.setLastLoginTime(LocalDateTime.now());
        userDO.setLastLoginIp(ipAddr);
        userMapper.updateById(userDO);

        AppLoginDTO appLoginDTO = new AppLoginDTO();
        appLoginDTO.setToken(StpUtil.getTokenValue());
        appLoginDTO.setIsFirst(isFirst);
        return appLoginDTO;
    }

    protected String getName() {
        Long userCount = userMapper.selectCount(null);
        return CommonConstant.USER_NICK_NAME_PREFIX + (userCount + 1);
    }
}
