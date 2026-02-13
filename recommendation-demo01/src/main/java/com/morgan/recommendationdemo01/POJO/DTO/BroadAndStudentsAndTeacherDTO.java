package com.morgan.recommendationdemo01.POJO.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BroadAndStudentsAndTeacherDTO {
    private BroadAndStudents broadAndStudents;
    private TeacherForShowDTO teacher;
}
