package com.morgan.recommendationdemo01.POJO.DO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.ReadOnlyProperty;
import java.time.LocalDateTime;

/**
 * 指标点关系表
 * 存放指标点和其他指标点的关联,和学院的关联
 * @note 一个节点跟他所有祖先节点的关联,每个祖先关联存一条,即表中存指标点所有的祖先节点
 * 关联指标点{@link RecNode}和所在学院{@link RecBroad}
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecRela {
    @Id
    @CreatedBy
    private Long id;
    /**
     * 节点id{@link RecNode#id}
     */
    private Long nodeId;
    /**
     * 本条记录关联的祖先节点id{@link RecNode#id}
     */
    private Long ancestorId;
    /**
     * 所在学院{@link RecBroad#id}
     */
    private Long broadId;
    /**
     * 本条关系中节点与祖先节点的层级差
     */
    private Byte level;

    @ReadOnlyProperty
    private LocalDateTime createTime;
    @ReadOnlyProperty
    private LocalDateTime updateTime;
}
