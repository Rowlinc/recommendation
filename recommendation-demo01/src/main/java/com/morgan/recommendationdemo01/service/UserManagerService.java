package com.morgan.recommendationdemo01.service;

import com.morgan.recommendationdemo01.POJO.DO.RecUser;
import com.morgan.recommendationdemo01.POJO.DTO.*;

import java.util.List;

public interface UserManagerService {
    void changeUserPassword(ChangePasswordDTO changePasswordDTO);

    List<Long> selectBroadIdsByUserId(Long userId);

    void deleteUser(Long userId);

    RecUser selectByAccount(String account);

    UserBasicMessageDTO selectBasicMessageByAccount(String account);

    CollegeAdminForShowDTO selectCollegeAdminByAccount(String account);

    TeacherForShowDTO selectTeacherByAccount(String account);

    StudentForShowDTO selectStudentByAccount(String account);

    RecUser selectUserById(Long userId);

    StudentForShowDTO selectStudentById(Long studentId);

    void resetUserPassword(Long userId);

    CollegeAdminForShowDTO insertCollegeAdmin(InsertCollegeAdminDTO collegeAdmin);

    CollegeAdminForShowDTO changeCollegeAdmin(InsertCollegeAdminDTO newCollegeAdmin);

    TeacherDTO insertTeacher(InsertTeacherDTO teacher);

    void insertStudent(InsertStudentDTO student);

    Long selectCollegeIdByUserId(Long userId);

    RecUser login(UserLoginDTO loginDTO);

    List<BroadAndStudents> selectAllBroadAndStudentsByCollegeId(Long collegeId);

    List<BroadAndMajors> selectAllBroadsAndMajorsByCollegeId(Long collegeId);

    List<BroadAndStudents> selectAllBroadAndStudentsByTeacherId(Long teacherId);

    List<BroadAndTeachers> selectAllBroadsAndTeachersByCollegeId(Long collegeId);

    List<TeacherDTO> selectAllTeachersByCollegeId(Long collegeId);

    List<BroadAndStudentsAndTeacherDTO> selectAllTeacherByCollegeId(Long collegeId, List<BroadAndStudents> broadAndStudents);

    void deleteTeacher(Long teacherId);

    void changeTeacher(ChangeTeacherDTO changeTeacherDTO);

    void deleteTeacherInBroad(DeleteTeacherInBroadDTO deleteTeacherInBroadDTO);

    List<RootNodeDTO> selectRootNodeAndApplyByStudentId(Long studentId);

    List<StudentResp> findStudentsByBroadId(Long broadId);

    StudentResp findStudentAllMessageById(Long studentId);
}
