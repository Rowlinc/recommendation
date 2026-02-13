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
@Schema(description = "修改专业")
public class ChangeMajorDTO {
    @Schema(description = "专业的id")
    private Long id;
    @Schema(description = "专业的新名字")
    private String name;
}
