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
@Schema(description = "添加材料时需要的信息")
public class InsertDocMessageDTO {
    private String applyNodeName;
    private String collegeName;
    private String broadName;
    private String majorName;
    private String studentAccount;
    private String studentName;
}
