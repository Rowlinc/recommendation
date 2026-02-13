package com.morgan.recommendationdemo01.POJO.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "要修改的导员的信息")
public class ChangeTeacherDTO {
    @Schema(description = "导员的id")
    private Long id;
    @Schema(description = "导员的名字")
    private String name;
    @Schema(description = "导员的用户名")
    private String account;
    @Schema(description = "导员的电话")
    private String phone;
}
