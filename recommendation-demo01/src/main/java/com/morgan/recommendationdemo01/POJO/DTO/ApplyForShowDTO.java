package com.morgan.recommendationdemo01.POJO.DTO;

import com.morgan.recommendationdemo01.POJO.DO.RecApply;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "学生申请信息")
public class ApplyForShowDTO {
    private Long id;
    private Long userId;
    private Long nodeId;
    private Long rootNodeId;
    private String name;
    @Schema(description = "本项的当前得分,得分上限参考要求")
    private Byte course;
    @Schema(description = "当前申请信息审核状态",implementation = RecApply.class,defaultValue = RecApply.STATUS_REVIEWING)
    private String status;
    private String rejectReason;
}
