package com.morgan.recommendationdemo01.POJO.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "返回给前端的学生信息")
public class StudentResp {
    private Long id;
    private String account;
    private String name;
    @Schema(description = "加权成绩,两位小数,0-100")
    private BigDecimal course;
    @Schema(description = "终审成绩")
    private BigDecimal score;
    @Schema(description = "排名")
    private Integer ranking;
    @Schema(description = "评语")
    private String comment;
    private String phone;
    @Schema(description = "是否核定完成,1评定完成/0未评定完成")
    private Integer verified;
}
