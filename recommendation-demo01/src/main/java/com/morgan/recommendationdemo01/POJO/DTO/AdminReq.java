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
@Schema(description = "修改或添加学院管理员/导员需要的信息")
public class AdminReq {
    @Schema(description = "学院管理员/导员编号,创建年份四位加六位身份辨识共十位",pattern = "^(20[0-9]{2})\\d{6}$")
    private String account;
    private String name;
    @Schema(description = "学院管理员/导员电话号码",pattern = "^1[3-9]\\d{9}$")
    private String phone;
    @Schema(description = "学院管理员/导员所在的学院id")
    private Long teaAdmCollegeId;

    public void setTeaAdmCollegeId(String idStr){
        if (idStr==null||idStr.trim().isEmpty()){
            this.teaAdmCollegeId=null;
        }else {
            this.teaAdmCollegeId=Long.parseLong(idStr);
        }
    }

}
