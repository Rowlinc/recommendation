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
@Schema(description = "大类和大类下所有的导员")
public class BroadAndTeachers {
    @Schema(description = "大类对象")
    @Builder.Default
    BroadForShowDTO broad=new BroadForShowDTO();
    @Schema(description = "大类下的所有导员")
    @Builder.Default
    List<TeacherDTO> teachers=new ArrayList<>();
}
