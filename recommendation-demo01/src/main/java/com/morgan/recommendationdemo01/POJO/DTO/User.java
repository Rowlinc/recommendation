package com.morgan.recommendationdemo01.POJO.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "当前登录用户的完整信息")
public class User {
    private Long id;
    private String account;
    private String name;
    private String role;
    private BigDecimal course;
    private String phone;
    private Long stuMajorId;
    private Long teaAdmCollegeId;
}
