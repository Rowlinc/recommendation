package com.morgan.recommendationdemo01.utils.converter;

import com.morgan.recommendationdemo01.POJO.DO.RecCollege;
import com.morgan.recommendationdemo01.POJO.DTO.InsertCollegeDTO;
import com.morgan.recommendationdemo01.POJO.DTO.CollegeForShowDTO;
import org.springframework.stereotype.Component;

/**
 * 类型转换器
 * 关联{@link RecCollege}
 */
@Component
public class CollegeConverter {

    public RecCollege insertCollegeToCollege(InsertCollegeDTO insertCollegeDTO) {
        if (insertCollegeDTO ==null) return null;
        return RecCollege.builder()
                .name(insertCollegeDTO.getName()).build();
    }

    public RecCollege collegeForShowToCollege(CollegeForShowDTO collegeForShowDTO) {
        if (collegeForShowDTO==null) return null;
        return RecCollege.builder()
                .id(collegeForShowDTO.getId())
                .name(collegeForShowDTO.getName()).build();
    }

    public CollegeForShowDTO collegeToCollegeForShow(RecCollege college) {
        if (college==null) return null;
        return CollegeForShowDTO.builder()
                .id(college.getId())
                .name(college.getName()).build();
    }
}
