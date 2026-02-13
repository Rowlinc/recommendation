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
@Schema(description = "添加成绩评定规则")
public class InsertRuleDTO {
    @Schema(description = "规则项名字,比如'加权成绩'")
    private String name;
    @Schema(description = "规则项在成绩中的占比,0-1,两位小数")
    private BigDecimal proportion;
    @Schema(description = "该规则项所属大类")
    private Long broadId;
    @Schema(description = "对本规则项的描述")
    private String description;
}
