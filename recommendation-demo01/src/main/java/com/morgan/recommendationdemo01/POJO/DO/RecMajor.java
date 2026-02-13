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
 * 专业表
 * @note 仅用于学生身份识别,不参与核心功能
 * 关联所在大类{@link RecBroad}
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecMajor {
    @Id
    @CreatedBy
    private Long id;
    private String name;
    /**
     * 所在大类{@link RecBroad#id}
     */
    private Long broadId;

    @ReadOnlyProperty
    private LocalDateTime createTime;
    @ReadOnlyProperty
    private LocalDateTime updateTime;
}
