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
 * 学院表
 * @note 仅用于辨识用户信息,不参与核心功能
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecCollege {
    @Id
    @CreatedBy
    private Long id;
    private String name;

    @ReadOnlyProperty
    private LocalDateTime createTime;
    @ReadOnlyProperty
    private LocalDateTime updateTime;
}
