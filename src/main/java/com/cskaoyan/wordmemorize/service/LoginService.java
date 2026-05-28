package com.cskaoyan.wordmemorize.service;

import com.cskaoyan.wordmemorize.dto.app.AppLoginDTO;
import com.cskaoyan.wordmemorize.request.PhoneCodeLoginCommand;
import com.cskaoyan.wordmemorize.request.PhoneNumberLoginCommand;

public interface LoginService {

    AppLoginDTO phoneNumberLogin(PhoneNumberLoginCommand command, String ipAddr);

    AppLoginDTO phoneCodeLogin(PhoneCodeLoginCommand command, String phoneNumber, String ipAddr);
}
