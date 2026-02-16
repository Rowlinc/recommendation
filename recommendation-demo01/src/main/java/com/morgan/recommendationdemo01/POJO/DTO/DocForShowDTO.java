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
@Schema(description = "申请项的材料作证")
public class DocForShowDTO {
    private Long id;
    private Long applyId;
    private String name;
    @Schema(description = "材料文件存储的相对路径,以 '学院名/大类名/专业名/学生姓名-学生账户' 为准")
    private String path;
}
