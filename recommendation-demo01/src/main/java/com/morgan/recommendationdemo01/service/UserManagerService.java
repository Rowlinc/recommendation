package com.morgan.recommendationdemo01.service;

import com.morgan.recommendationdemo01.POJO.DO.RecUser;
import com.morgan.recommendationdemo01.POJO.DTO.*;

import java.util.List;

public interface UserManagerService {
    void changeUserPassword(Long userId,String password);

    List<Long> selectBroadIdsByUserId(Long userId);

    void deleteUser(Long userId);

    RecUser selectByAccount(String account);

    UserBasicMessageDTO selectBasicMessageByAccount(String account);

//    CollegeAdminForShowDTO selectCollegeAdminByAccount(String account);
//
//    TeacherForShowDTO selectTeacherByAccount(String account);
//
//    StudentForShowDTO selectStudentByAccount(String account);

    RecUser selectUserById(Long userId);

    StudentForShowDTO selectStudentById(Long studentId);

    void resetUserPassword(Long userId);

    void insertCollegeAdmin(AdminReq collegeAdmin);

//    CollegeAdminForShowDTO changeCollegeAdmin(AdminReq newCollegeAdmin);

    void insertTeacher(AdminReq newTeacher,Long broadId);

    void insertStudent(InsertStudentDTO student);

    Long selectCollegeIdByUserId(Long userId);

    RecUser login(UserLoginDTO loginDTO);

//    List<BroadAndStudents> selectAllBroadAndStudentsByCollegeId(Long collegeId);

    List<BroadAndMajors> selectAllBroadsAndMajorsByCollegeId(Long collegeId);

//    List<BroadAndStudents> selectAllBroadAndStudentsByTeacherId(Long teacherId);

    List<BroadAndTeachers> selectAllBroadsAndTeachersByCollegeId(Long collegeId);

//    List<TeacherDTO> selectAllTeachersByCollegeId(Long collegeId);

//    List<BroadAndStudentsAndTeacherDTO> selectAllTeacherByCollegeId(Long collegeId, List<BroadAndStudents> broadAndStudents);

    void deleteTeacher(Long teacherId);

    void changeTeacher(ChangeTeacherDTO changeTeacherDTO);

    void deleteTeacherPermission(Long teacherId,Long broadId);

    List<RootNodeDTO> selectRootNodeAndApplyByStudentId(Long studentId);

//    List<StudentResp> findStudentsByBroadId(Long broadId);

    List<StudentResp> findStudentsByMajorId(Long majorId);

    StudentResp findStudentAllMessageById(Long studentId);
}
