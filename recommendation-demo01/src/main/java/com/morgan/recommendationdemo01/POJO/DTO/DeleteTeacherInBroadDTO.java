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
@Schema(description = "删除导员管辖某个大类的权限")
public class DeleteTeacherInBroadDTO {
    @Schema(description = "要删除权限的导员id")
    private Long teacherId;
    @Schema(description = "要删除权限的大类id")
    private Long broadId;
}
