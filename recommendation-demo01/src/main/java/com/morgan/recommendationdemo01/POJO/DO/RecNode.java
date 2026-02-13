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
 * 指标点表
 * 存储单个指标点及基本信息
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecNode {
    @Id
    @CreatedBy
    private Long id;
    private String name;
    /**
     * 本项最高的得分,在创建的时候由前端给出
     */
    private Byte maxCourse;
    /**
     * 本项能提交的最大子项数,在创建的时候由前端给出
     */
    private Byte maxCount;
    private Long broadId;
    private String description;

    @ReadOnlyProperty
    private LocalDateTime createTime;
    @ReadOnlyProperty
    private LocalDateTime updateTime;
}
