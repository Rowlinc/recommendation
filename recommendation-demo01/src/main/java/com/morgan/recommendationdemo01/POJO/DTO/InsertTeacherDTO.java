package com.morgan.recommendationdemo01.POJO.DTO;

import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.lang.Nullable;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "添加导员时需要采集的导员信息")
public class InsertTeacherDTO {
    @Schema(description = "导员编号",pattern = "^(20[0-9]{2})\\d{6}$")
    private String account;
    @Schema(description = "导员姓名",example = "张三")
    private String name;
    @Schema(description = "导员电话号码",pattern = "^1[3-9]\\d{9}$")
    private String phone;
    @Schema(description = "导员所在的学院")
    private Long teaAdmCollegeId;
    @Nullable
    @Schema(description = "当前添加导员的大类的id")
    private Long broadId;
}
