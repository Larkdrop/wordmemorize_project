package com.cskaoyan.wordmemorize.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "发送登录验证码请求")
public class SendLoginCodeCommand {

    @Schema(description = "手机号", requiredMode = Schema.RequiredMode.REQUIRED)
    private String phoneNumber;
}
