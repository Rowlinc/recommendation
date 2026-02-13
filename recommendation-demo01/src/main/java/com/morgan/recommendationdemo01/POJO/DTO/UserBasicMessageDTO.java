package com.morgan.recommendationdemo01.POJO.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "用户基本信息")
public class UserBasicMessageDTO {
    @Schema(description = "用户账号")
    private String account;
    @Schema(description = "用户姓名")
    private String name;
    @Schema(description = "用户角色")
    private String role;
    @Schema(description = "所在学院")
    private Long teaAdmCollegeId;
}
