package com.morgan.recommendationdemo01.POJO.DTO;

import com.morgan.recommendationdemo01.POJO.node.TreeNode;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "大类及大类的规则和指标点")
public class BroadAndRulesAndNodes {
    @Builder.Default
    private BroadForShowDTO broad = new BroadForShowDTO();
    @Builder.Default
    private List<RuleForShowDTO> rules = new ArrayList<>();
    @Builder.Default
    private List<TreeNode> nodes = new ArrayList<>();
}
