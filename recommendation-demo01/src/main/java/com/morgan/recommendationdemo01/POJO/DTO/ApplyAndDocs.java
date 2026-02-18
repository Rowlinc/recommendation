package com.morgan.recommendationdemo01.POJO.DTO;

import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "学生申请和该申请对应的所有文件")
public class ApplyAndDocs {
    @Schema(description = "学生申请对象")
    @Builder.Default
    private ApplyForShowDTO apply=new ApplyForShowDTO();
    @ArraySchema(schema = @Schema(description = "申请文件对象"))
    @Builder.Default
    private List<DocForShowDTO> docs=new ArrayList<>();
}
