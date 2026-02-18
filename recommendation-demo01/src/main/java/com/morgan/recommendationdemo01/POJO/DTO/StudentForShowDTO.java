package com.morgan.recommendationdemo01.POJO.DTO;

import com.morgan.recommendationdemo01.POJO.DO.RecUser;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "学生信息")
public class StudentForShowDTO {
    private Long id;
    @Schema(description = "学生编号,创建年份四位加六位身份辨识共十位",pattern = "^(20[0-9]{2})\\d{6}$")
    private String account;
    private String name;
    @Schema(description = "学生的角色权限",implementation = RecUser.class,defaultValue = RecUser.ROLE_STUDENT)
    private String role;
    @Schema(description = "学生的加权成绩,0-100,两位小数",pattern = "^((100)|(100\\.0{1,2})|([1-9]?\\d(\\.\\d{1,2})?))$")
    private BigDecimal course;
    @Schema(description = "学生电话号码",pattern = "^1[3-9]\\d{9}$")
    private String phone;
    @Schema(description = "学生所在的专业id")
    private Long stuMajorId;
    private Long broadId;
    @Schema(description = "学生当前已经提交的申请和对应的材料")
    @Builder.Default
    private List<ApplyAndDocs> applyAndDocs=new ArrayList<>();
}
