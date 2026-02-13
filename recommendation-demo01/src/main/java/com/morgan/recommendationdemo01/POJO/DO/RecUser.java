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
 * 用户表,包括学生,导员,学院管理员和超级管理员
 * 关联学生所在的专业{@link RecMajor}或导师和管理员所在的学院{@link RecCollege}
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecUser {
    @Schema(description = "超级管理员")
    public static final String ROLE_ADMIN ="super_admin";
    @Schema(description = "学院管理员")
    public static final String ROLE_COADMIN="college_admin";
    @Schema(description = "导员")
    public static final String ROLE_TEACHER="teacher";
    @Schema(description = "学生")
    public static final String ROLE_STUDENT="student";

    @Id
    @CreatedBy
    private Long id;
    private String account;
    private String password;
    private String name;
    private BigDecimal course;
    private String role;
    private String phone;
    /**
     * 学生对应专业id{@link RecMajor},导员和管理员可为空
     */
    private Long stuMajorId;
    /**
     * 导员和管理员对应学院id{@link RecCollege},学生可为空
     */
    private Long teaAdmCollegeId;

    @ReadOnlyProperty
    private LocalDateTime createTime;
    @ReadOnlyProperty
    private LocalDateTime updateTime;
}
