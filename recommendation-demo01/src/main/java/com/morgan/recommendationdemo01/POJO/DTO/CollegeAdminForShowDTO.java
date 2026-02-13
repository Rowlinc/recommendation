package com.morgan.recommendationdemo01.POJO.DTO;

import com.morgan.recommendationdemo01.POJO.DO.RecUser;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "学院管理员信息")
public class CollegeAdminForShowDTO {
    private Long id;
    @Schema(description = "学院管理员编号,创建年份四位加六位身份辨识共十位",pattern = "^(20[0-9]{2})\\d{6}$")
    private String account;
    private String name;
    @Schema(description = "学院管理员电话号码",pattern = "^1[3-9]\\d{9}$")
    private String phone;
    @Schema(description = "学院管理员的角色权限",implementation = RecUser.class,defaultValue = RecUser.ROLE_COADMIN)
    private String role;
    @Schema(description = "学院管理员所在的学院id")
    private Long teaAdmCollegeId;
}
