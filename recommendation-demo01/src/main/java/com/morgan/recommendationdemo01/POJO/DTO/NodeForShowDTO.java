package com.morgan.recommendationdemo01.POJO.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashMap;
import java.util.Map;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "返回给前端的指标点信息")
public class NodeForShowDTO {
    private Long id;
    private String name;
    private Byte maxCourse;
    private Byte maxCount;
    private Long broadId;
    private String description;
    @Schema(description = "键是祖先节点id,值是level")
    private Map<Long,Byte> ancestors= new HashMap<>();
}
