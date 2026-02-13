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
@Schema(description = "专业信息")
public class MajorForShowDTO {
    private Long id;
    private String name;
    @Schema(description = "关联的大类id")
    private Long broadId;
}
