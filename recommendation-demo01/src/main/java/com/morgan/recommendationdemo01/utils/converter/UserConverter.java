package com.morgan.recommendationdemo01.utils.converter;

import com.morgan.recommendationdemo01.POJO.DO.RecUser;
import com.morgan.recommendationdemo01.POJO.DTO.*;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserConverter {
    public RecUser studentToUser(InsertStudentDTO student) {
        if (student==null)return null;
        return RecUser.builder()
                .account(student.getAccount())
                .password(student.getPassword())
                .name(student.getName())
                .course(student.getCourse())
                .phone(student.getPhone())
                .stuMajorId(student.getStuMajorId()).build();
    }

    public RecUser insertTeacherToUser(InsertTeacherDTO insertTeacherDTO) {
        if (insertTeacherDTO ==null) return null;
        return RecUser.builder()
                .account(insertTeacherDTO.getAccount())
                .name(insertTeacherDTO.getName())
                .phone(insertTeacherDTO.getPhone())
                .teaAdmCollegeId(insertTeacherDTO.getTeaAdmCollegeId()).build();
    }

    public RecUser insertCollegeAdminToUser(InsertCollegeAdminDTO insertCollegeAdminDTO) {
        if (insertCollegeAdminDTO ==null) return null;
        return RecUser.builder()
                .account(insertCollegeAdminDTO.getAccount())
                .password(insertCollegeAdminDTO.getPassword())
                .name(insertCollegeAdminDTO.getName())
                .phone(insertCollegeAdminDTO.getPhone())
                .teaAdmCollegeId(insertCollegeAdminDTO.getTeaAdmCollegeId()).build();
    }

    public RecUser changePasswordToUser(ChangePasswordDTO changePasswordDTO) {
        if (changePasswordDTO==null) return null;
        return RecUser.builder()
                .id(changePasswordDTO.getId())
                .password(changePasswordDTO.getPassword()).build();
    }

    public CollegeAdminForShowDTO userToCollegeAdminForShow(RecUser user) {
        if (user==null) return null;
        return CollegeAdminForShowDTO.builder()
                .id(user.getId())
                .account(user.getAccount())
                .name(user.getName())
                .phone(user.getPhone())
                .role(user.getRole())
                .teaAdmCollegeId(user.getTeaAdmCollegeId()).build();
    }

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

    public TeacherForShowDTO userToTeacherForShow(RecUser user, List<Long> broadIds) {
        if (user==null) return null;
        return TeacherForShowDTO.builder()
                .id(user.getId())
                .account(user.getAccount())
                .name(user.getName())
                .phone(user.getPhone())
                .role(user.getRole())
                .teaAdmCollegeId(user.getTeaAdmCollegeId())
                .broadIds(broadIds).build();
    }

    public TeacherDTO userToTeacherDTO(RecUser user,List<Long> broadIds,List<String> broadNames){
        if(user==null)return null;
        return TeacherDTO.builder()
                .id(user.getId())
                .account(user.getAccount())
                .name(user.getName())
                .phone(user.getPhone())
                .role(user.getRole())
                .teaAdmCollegeId(user.getTeaAdmCollegeId())
                .broadIds(broadIds)
                .broadNames(broadNames).build();
    }

    public SuperAdminForShowDTO userToSuperAdminForShow(RecUser user) {
        if (user==null) return null;
        return SuperAdminForShowDTO.builder()
                .id(user.getId())
                .account(user.getAccount())
                .name(user.getName())
                .role(user.getRole()).build();
    }

    public UserBasicMessageDTO userToUserBasicMessage(RecUser user){
        if (user==null) return null;
        return UserBasicMessageDTO.builder()
                .account(user.getAccount())
                .name(user.getName())
                .role(user.getRole())
                .teaAdmCollegeId(user.getTeaAdmCollegeId()).build();
    }
}
