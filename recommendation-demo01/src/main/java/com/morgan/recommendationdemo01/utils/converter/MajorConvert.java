package com.morgan.recommendationdemo01.utils.converter;

import com.morgan.recommendationdemo01.POJO.DO.RecMajor;
import com.morgan.recommendationdemo01.POJO.DTO.InsertMajorDTO;
import com.morgan.recommendationdemo01.POJO.DTO.MajorForShowDTO;
import org.springframework.stereotype.Component;

/**
 * 类型转换器
 * 关联{@link RecMajor}
 */
@Component
public class MajorConvert {
    public RecMajor insertMajorToMajor(InsertMajorDTO insertMajorDTO) {
        if (insertMajorDTO == null) return null;
        return RecMajor.builder()
                .name(insertMajorDTO.getName())
                .broadId(insertMajorDTO.getBroadId()).build();
    }

    public RecMajor majorForShowToMajor(MajorForShowDTO majorForShowDTO) {
        if (majorForShowDTO==null) return null;
        return RecMajor.builder()
                .id(majorForShowDTO.getId())
                .name(majorForShowDTO.getName())
                .broadId(majorForShowDTO.getBroadId()).build();
    }

    public MajorForShowDTO majorToMajorForShow(RecMajor major) {
        if (major==null) return null;
        return MajorForShowDTO.builder()
                .id(major.getId())
                .name(major.getName())
                .broadId(major.getBroadId()).build();
    }
}
