package com.morgan.recommendationdemo01.utils.converter;

import com.morgan.recommendationdemo01.POJO.DO.RecNode;
import com.morgan.recommendationdemo01.POJO.DTO.InsertNodeDTO;
import com.morgan.recommendationdemo01.POJO.DTO.NodeForShowDTO;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class NodeConverter {
    public RecNode insertNodeToNode(InsertNodeDTO insertNodeDTO){
        if (insertNodeDTO==null) return null;
        return RecNode.builder()
                .name(insertNodeDTO.getName())
                .maxCount(insertNodeDTO.getMaxCount())
                .maxCourse(insertNodeDTO.getMaxCourse())
                .broadId(insertNodeDTO.getBroadId())
                .description(insertNodeDTO.getDescription()).build();
    }

}
