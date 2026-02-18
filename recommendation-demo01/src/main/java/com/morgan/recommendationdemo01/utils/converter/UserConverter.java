package com.morgan.recommendationdemo01.utils.converter;

import com.morgan.recommendationdemo01.POJO.DO.RecUser;
import com.morgan.recommendationdemo01.POJO.DTO.*;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserConverter {

    public StudentForShowDTO userToStudentForShowDTO(RecUser user,Long broadId,List<ApplyAndDocs> applyAndDocs) {
        if (user==null) return null;
        return StudentForShowDTO.builder()
                .id(user.getId())
                .account(user.getAccount())
                .name(user.getName())
                .phone(user.getPhone())
                .role(user.getRole())
                .course(user.getCourse())
                .stuMajorId(user.getStuMajorId())
                .broadId(broadId)
                .applyAndDocs(applyAndDocs).build();
    }
}
