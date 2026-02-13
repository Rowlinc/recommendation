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
@Schema(description = "修改大类")
public class ChangeBroadDTO {
    @Schema(description = "大类的id")
    private Long id;
    @Schema(description = "大类的新名字")
    private String name;
}
