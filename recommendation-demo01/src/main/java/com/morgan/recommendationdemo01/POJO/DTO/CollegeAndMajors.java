package com.morgan.recommendationdemo01.POJO.DTO;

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
@Schema(description = "所有学院和对应的专业的信息")
public class CollegeAndMajors {
    @Schema(description = "学院对象",implementation = CollegeForShowDTO.class)
    CollegeForShowDTO college=new CollegeForShowDTO();
    @ArraySchema(schema = @Schema(description = "专业对象"))
    List<MajorForShowDTO> majors=new ArrayList<>();
}
