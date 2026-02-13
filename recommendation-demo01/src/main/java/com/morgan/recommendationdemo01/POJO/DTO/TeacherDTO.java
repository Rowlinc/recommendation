package com.morgan.recommendationdemo01.POJO.DTO;

import com.morgan.recommendationdemo01.POJO.DO.RecUser;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "导员信息及管辖大类的id和姓名")
public class TeacherDTO {
    private Long id;
    @Schema(description = "导员的角色权限",implementation = RecUser.class,defaultValue = RecUser.ROLE_TEACHER)
    private String role;
    @Schema(description = "导员编号,创建年份四位加六位身份辨识共十位",pattern = "^(20[0-9]{2})\\d{6}$")
    private String account;
    private String name;
    @Schema(description = "导员电话号码",pattern = "^1[3-9]\\d{9}$")
    private String phone;
    @Schema(description = "导员所在的学院id")
    private Long teaAdmCollegeId;
    @ArraySchema(schema = @Schema(description = "导员管理的大类的id",type = "integer",format = "int64"))
    @Builder.Default
    private List<Long> broadIds=new ArrayList<>();
    @Schema(description = "导员管理的大类的名字")
    @Builder.Default
    private List<String> broadNames=new ArrayList<>();
}
