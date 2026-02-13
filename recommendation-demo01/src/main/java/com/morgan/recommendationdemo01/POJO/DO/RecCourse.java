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

/**
 * 总成绩表,存放所有项最终得到的总成绩
 * @note 仅用于统计与展示,不参与核心功能
 * 关联成绩所属学生{@link RecUser}和学生所在学院{@link RecBroad}
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecCourse {
    @Schema(description = "已认定")
    public static final String STATUS_DONE="done";
    @Schema(description = "未认定")
    public static final String STATUS_NOT_DONE="notDone";

    @Id
    @CreatedBy
    private Long id;
    /**
     * 该成绩所属学生{@link RecUser#id}
     */
    private Long userId;
    /**
     * 该成绩所属学生所在大类id{@link RecBroad#id}
     */
    private Long broadId;
    /**
     * 最终成绩,0-100,两位小数
     */
    private BigDecimal finalCourse;
    /**
     * 此成绩是否认定,done/notDone
     */
    private String status;

    @ReadOnlyProperty
    private LocalDateTime createTime;
    @ReadOnlyProperty
    private LocalDateTime updateTime;
}
