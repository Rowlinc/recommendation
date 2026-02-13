package com.morgan.recommendationdemo01.POJO.DTO;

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
@Schema(description = "学院信息和对应的学院管理员信息")
public class CollegeAndAdmin {
    @Schema(description = "学院对象")
    CollegeForShowDTO college=new CollegeForShowDTO();
    @Schema(description = "学院管理员对象")
    List<CollegeAdminForShowDTO> collegeAdmins=new ArrayList<>();
}
