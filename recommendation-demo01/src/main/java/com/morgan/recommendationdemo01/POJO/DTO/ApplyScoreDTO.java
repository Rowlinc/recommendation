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
@Schema(description = "给学生打分需要的信息")
public class ApplyScoreDTO {
    @Schema(description = "要打分的申请id")
    private Long applyId;
    @Schema(description = "要给的分数,如果是0分代表驳回")
    private Byte course;
    @Schema(description = "打分的相关批语,如果是驳回这条同时作为驳回理由")
    private String suggestion;
}
