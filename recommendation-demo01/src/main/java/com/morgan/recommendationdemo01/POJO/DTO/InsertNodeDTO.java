package com.morgan.recommendationdemo01.POJO.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.lang.Nullable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "添加指标点需要的信息")
public class InsertNodeDTO {
    private String name;
    @Nullable
    @Schema(description = "本项最高的得分,在创建的时候由前端给出")
    private Byte maxCourse;
    @Nullable
    @Schema(description = "本项能提交的最大子项数,在创建的时候由前端给出")
    private Byte maxCount;
    @Schema(description = "父节点id,若没有节点设为0")
    private Long parentId;
    @Schema(description = "要添加到的大类id")
    private Long broadId;
    @Schema(description = "指标点描述")
    private String description;
}
