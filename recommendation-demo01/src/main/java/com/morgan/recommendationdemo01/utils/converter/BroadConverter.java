package com.morgan.recommendationdemo01.utils.converter;

import com.morgan.recommendationdemo01.POJO.DO.RecBroad;
import com.morgan.recommendationdemo01.POJO.DTO.BroadForShowDTO;
import com.morgan.recommendationdemo01.POJO.DTO.InsertBroadDTO;
import org.springframework.stereotype.Component;

/**
 * 类型转换器
 * 关联{@link RecBroad}
 */
@Component
public class BroadConverter {
    public RecBroad insertBroadToBroad(InsertBroadDTO insertBroadDTO) {
        if (insertBroadDTO ==null) return null;
        return RecBroad.builder()
                .name(insertBroadDTO.getName())
                .collegeId(insertBroadDTO.getCollegeId()).build();
    }

    public RecBroad broadForShowToBroad(BroadForShowDTO broadForShowDTO) {
        if (broadForShowDTO==null) return null;
        return RecBroad.builder()
                .id(broadForShowDTO.getId())
                .name(broadForShowDTO.getName())
                .collegeId(broadForShowDTO.getCollegeId()).build();
    }

    public BroadForShowDTO broadToBroadForShow(RecBroad broad) {
        if (broad==null) return null;
        return BroadForShowDTO.builder()
                .id(broad.getId())
                .name(broad.getName())
                .collegeId(broad.getCollegeId()).build();
    }
}
