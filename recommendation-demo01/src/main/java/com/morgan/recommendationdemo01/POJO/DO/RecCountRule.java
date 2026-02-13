package com.morgan.recommendationdemo01.POJO.DO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.ReadOnlyProperty;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 成绩占比规则表
 * 每条数据是一个占比项
 * 一整条占比规则对应包括多个占比项,对应一个大类
 * 关联所属的学院{@link RecBroad}
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RecCountRule {
    @Id
    @CreatedBy
    private Long id;
    /**
     * 规则项名字,比如"加权成绩"
     */
    private String name;
    /**
     * 规则项占比,0-1,两位小数
     */
    private BigDecimal proportion;
    /**
     * 该规则项所属学院{@link RecBroad#id}
     */
    private Long broadId;
    /**
     * 该规则项详细描述
     */
    private String description;

    @ReadOnlyProperty
    private LocalDateTime createTime;
    @ReadOnlyProperty
    private LocalDateTime updateTime;
}
