package com.morgan.recommendationdemo01.POJO.DTO;

import com.morgan.recommendationdemo01.POJO.DO.RecUser;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 用户类{@link RecUser}在学生方向的映射
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "学生注册的时候需要的信息")
public class InsertStudentDTO {
    @Schema(description = "学生编号,创建年份四位加六位身份辨识共十位",pattern = "^(20[0-9]{2})\\d{6}$")
    private String account;
    @Schema(description = "用户密码,8-16位,必须包括大小写字母和数字,不允许特殊字符,登录的时候如果检测到不符合规范提醒修改,修改的时候必须符合规范",
            pattern = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[a-zA-Z\\d]{8,16}$",
            example ="Example123")
    private String password;
    private String name;
    @Schema(description = "学生的加权成绩,0-100,两位小数",pattern = "^((100)|(100\\.0{1,2})|([1-9]?\\d(\\.\\d{1,2})?))$")
    private BigDecimal course;
    @Schema(description = "学生电话号码",pattern = "^1[3-9]\\d{9}$")
    private String phone;
    @Schema(description = "学生所在的专业id")
    private Long stuMajorId;
}
