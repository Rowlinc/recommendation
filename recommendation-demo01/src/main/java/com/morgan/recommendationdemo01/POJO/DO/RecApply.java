package com.morgan.recommendationdemo01.POJO.DO;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.ReadOnlyProperty;
import java.time.LocalDateTime;

/**
 * 学生申请项表
 * 用于记录学生的单项申请
 * 关联用户表(学生){@link RecUser},指标点表{@link RecNode}
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecApply {
    @Schema(description = "审核中")
    public static final String STATUS_REVIEWING="reviewing";
    @Schema(description = "已审核")
    public static final String STATUS_REVIEWED="reviewed";
    @Schema(description = "已驳回")
    public static final String STATUS_REJECTED ="rejected";

    /**
     * @note 主键生成策略为雪花算法
     */
    @Id
    @CreatedBy
    private Long id;
    /**
     * 申请学生id
     * 关联{@link RecUser#id}
     */
    private Long userId;
    /**
     * 所在的叶子指标点id
     * 关联{@link RecNode#id}
     */
    private Long nodeId;
    /**
     * 所在叶子指标点的根节点
     */
    private Long rootNodeId;
    /**
     * 完整的指标名称
     */
    private String name;
    /**
     * 该项所得分数
     */
    private Byte course;
    /**
     * 审核状态
     */
    private String status;
    /**
     * 审核状态为驳回的话驳回的理由
     */
    private String rejectReason;

    @ReadOnlyProperty
    private LocalDateTime createTime;
    @ReadOnlyProperty
    private LocalDateTime updateTime;
}
