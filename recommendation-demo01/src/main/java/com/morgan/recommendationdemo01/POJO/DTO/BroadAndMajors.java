package com.morgan.recommendationdemo01.POJO.DTO;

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
@Schema(description = "大类和该大类下的专业")
public class BroadAndMajors {
    @Schema(description = "大类")
    @Builder.Default
    private BroadForShowDTO broad = new BroadForShowDTO();
    @Schema(description = "该大类下的专业")
    @Builder.Default
    private List<MajorForShowDTO> majors = new ArrayList<>();
}
