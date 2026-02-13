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
 * 提交材料表,关联学生的提交项{@link RecApply},每一项可能多份材料
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecDoc {
    @Id
    @CreatedBy
    private Long id;
    private Long applyId;
    /**
     * 业务中要获取的文件名以: 提交项全名称{@link RecApply#name}-学生文件名称 为准
     * @note 前端接收学生文件名称,后端进行拼接
     */
    private String name;
    /**
     * 文件存储相对路径以:
     * 学院名{@link RecCollege#name}/大类名{@link RecBroad#name}/专业名{@link RecMajor#name}/学生账户{@link RecUser#account}-学生姓名{@link RecUser#name}为准
     * @note 此属性存储相对路径名称
     */
    private String path;

    @ReadOnlyProperty
    private LocalDateTime createTime;
    @ReadOnlyProperty
    private LocalDateTime updateTime;
}
