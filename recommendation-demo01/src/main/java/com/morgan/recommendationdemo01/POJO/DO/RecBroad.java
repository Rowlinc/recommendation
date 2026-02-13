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
 * 大类表
 * 用于设置成绩占比规则,指标点和导员管辖范围的
 * 关联学院表{@link RecCollege}
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecBroad {
    @Id
    @CreatedBy
    private Long id;
    private String name;
    /**
     * 所在学院id{@link RecCollege#id}
     */
    private Long collegeId;

    @ReadOnlyProperty
    private LocalDateTime createTime;
    @ReadOnlyProperty
    private LocalDateTime updateTime;
}
