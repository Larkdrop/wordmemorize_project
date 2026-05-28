package com.cskaoyan.wordmemorize.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "手机号验证码登录请求")
public class PhoneCodeLoginCommand {

    @Schema(description = "手机号", requiredMode = Schema.RequiredMode.REQUIRED)
    private String phoneNumber;

    @Schema(description = "验证码", requiredMode = Schema.RequiredMode.REQUIRED)
    private String code;

    @Schema(description = "显示名称")
    private String displayName;

    @Schema(description = "头像 URL")
    private String photoUrl;

    @Schema(description = "邮箱")
    private String email;
}
