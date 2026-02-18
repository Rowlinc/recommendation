package com.morgan.recommendationdemo01.POJO.DO;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.ReadOnlyProperty;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecVerified {
    @Schema(description = "已裁定的成绩")
    public static final Integer VERIFIED=1;
    @Schema(description = "未裁定的成绩")
    public static final Integer UNVERIFIED=0;
    /**
     * 主键与user的主键一致
     */
    @Id
    private Long id;
    /**
     * 记录经过大类推免规则计算后的最终成绩
     */
    private BigDecimal score;
    /**
     * 记录该学生当前排名
     */
    private Integer ranking;
    /**
     * 记录该评分的理由原因,可不填
     */
    private String comment;
    /**
     * 记录当前状态为已裁定1/未裁定0
     */
    private Integer verified;
    @ReadOnlyProperty
    private LocalDateTime createTime;
    @ReadOnlyProperty
    private LocalDateTime updateTime;
}
