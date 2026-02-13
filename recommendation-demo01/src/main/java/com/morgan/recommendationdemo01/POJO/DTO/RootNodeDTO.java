package com.morgan.recommendationdemo01.POJO.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "返回根节点和根节点下的所有申请")
public class RootNodeDTO {
    private Long rootNodeId;
    private String rootNodeName;
    @Builder.Default
    private List<ApplyForShowDTO> apply=new ArrayList<>();
}
