package com.morgan.recommendationdemo01.POJO.node;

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
@Schema(description = "指标点链表的节点")
public class TreeNode {
    private Long id;
    private String name;
    private Byte maxCourse;
    private Byte maxCount;
    private Long broadId;
    private Long parentId;
    private String description;
    @Builder.Default
    private List<TreeNode> children=new ArrayList<>();
}
