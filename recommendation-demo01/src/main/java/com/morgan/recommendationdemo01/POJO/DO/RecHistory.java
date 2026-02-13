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
 * 审核历史记录表
 * 关联审核员{@link RecUser}和被审核项目{@link RecApply}
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecHistory {
    @Id
    @CreatedBy
    private Long id;
    /**
     * 此项审核记录的审核导员{@link RecUser#id}
     */
    private Long userId;
    /**
     * 要被审核的项{@link RecApply#id}
     */
    private Long applyId;
    /**
     * 本次审核的分数
     * @note 0分代表打回
     */
    private Byte course;
    private String suggestion;

    @ReadOnlyProperty
    private LocalDateTime createTime;
    @ReadOnlyProperty
    private LocalDateTime updateTime;
}
