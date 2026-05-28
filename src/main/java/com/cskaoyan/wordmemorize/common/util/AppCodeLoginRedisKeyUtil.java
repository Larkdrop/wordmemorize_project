package com.cskaoyan.wordmemorize.common.util;

public final class AppCodeLoginRedisKeyUtil {

    private static final String LOGIN_CODE_KEY_PREFIX = "login:code:";
    private static final String LOGIN_SEND_KEY_PREFIX = "login:send:";

    private AppCodeLoginRedisKeyUtil() {
    }

    public static String buildCodeKey(String phoneNumber) {
        return LOGIN_CODE_KEY_PREFIX + phoneNumber;
    }

    public static String buildCooldownKey(String phoneNumber) {
        return LOGIN_SEND_KEY_PREFIX + phoneNumber;
    }
}
