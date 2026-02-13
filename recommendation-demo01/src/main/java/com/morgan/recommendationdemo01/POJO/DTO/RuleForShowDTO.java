package com.morgan.recommendationdemo01.POJO.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "返回给前端的规则项信息")
public class RuleForShowDTO {
    private Long id;
    @Schema(description = "规则项名字,比如加权成绩")
    private String name;
    @Schema(description = "规则项占比,0-1,两位小数")
    private BigDecimal proportion;
    @Schema(description = "该规则项所属学院")
    private Long broadId;
    @Schema(description = "该规则项详细描述")
    private String description;
}
