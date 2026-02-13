package com.morgan.recommendationdemo01.POJO.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "用户登录所需要的信息")
public class UserLoginDTO {
    @Schema(description = "用户编号,创建年份四位加六位身份辨识共十位",pattern = "^(20[0-9]{2})\\d{6}$")
    private String account;
    @Schema(description = "用户密码,8-16位,必须包括大小写字母和数字,不允许特殊字符,登录的时候如果检测到不符合规范提醒修改,修改的时候必须符合规范",
            pattern = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[a-zA-Z\\d]{8,16}$",
            example ="Example123")
    private String password;
}
