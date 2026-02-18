package com.morgan.recommendationdemo01.controller;

import com.morgan.recommendationdemo01.POJO.DO.RecDoc;
import com.morgan.recommendationdemo01.POJO.DO.RecUser;
import com.morgan.recommendationdemo01.POJO.DTO.*;
import com.morgan.recommendationdemo01.POJO.VO.Result;
import com.morgan.recommendationdemo01.component.JWTComponent;
import com.morgan.recommendationdemo01.component.exception.BusinessException;
import com.morgan.recommendationdemo01.component.exception.Code;
import com.morgan.recommendationdemo01.service.ApplyReviewService;
import com.morgan.recommendationdemo01.service.BasicDataService;
import com.morgan.recommendationdemo01.service.UserManagerService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * 开放的api接口
 * @note 用于无需权限的操作
 */
@RequestMapping("/api/open/")
@RestController
@RequiredArgsConstructor
@CrossOrigin(exposedHeaders = "token")
public class OpenController {
    private final UserManagerService userManagerService;
    private final JWTComponent jwtComponent;
    private final BasicDataService basicDataService;
    private final ApplyReviewService applyReviewService;

    @Operation(summary = "登录接口",
            description = "返回刚刚登录的用户的基本信息并存储id和角色到token")
    @PostMapping("login")
    public Result login(@RequestBody UserLoginDTO userLoginDTO, HttpServletResponse response){
        RecUser user = userManagerService.login(userLoginDTO);
        switch (user.getRole()) {
            case RecUser.ROLE_ADMIN -> {
                User superAdmin = User.builder()
                        .id(user.getId())
                        .account(user.getAccount())
                        .name(user.getName())
                        .role(user.getRole()).build();
                String token = jwtComponent.encode(Map.of("uid", superAdmin.getId(), "role", superAdmin.getRole()));
                response.addHeader("token", token);
                return Result.success(Code.BUSINESS_IDENTIFY_VERIFY_SUCCESS, superAdmin);
            }
            case RecUser.ROLE_COADMIN -> {
//                CollegeAdminForShowDTO collegeAdminForShowDTO = userManagerService.selectCollegeAdminByAccount(userLoginDTO.getAccount());
                User collegeAdmin=User.builder()
                        .id(user.getId())
                        .account(user.getAccount())
                        .name(user.getName())
                        .phone(user.getPhone())
                        .role(user.getRole())
                        .teaAdmCollegeId(user.getTeaAdmCollegeId()).build();
                String token = jwtComponent.encode(Map.of("uid", collegeAdmin.getId(), "role", collegeAdmin.getRole()));
                response.addHeader("token", token);
                return Result.success(Code.BUSINESS_IDENTIFY_VERIFY_SUCCESS, collegeAdmin);
            }
            case RecUser.ROLE_TEACHER -> {
//                TeacherForShowDTO teacherForShowDTO = userManagerService.selectTeacherByAccount(user.getAccount());
                User teacher=User.builder()
                        .id(user.getId())
                        .account(user.getAccount())
                        .name(user.getName())
                        .phone(user.getPhone())
                        .role(user.getRole())
                        .teaAdmCollegeId(user.getTeaAdmCollegeId()).build();
                String token = jwtComponent.encode(Map.of("uid", teacher.getId(), "role", teacher.getRole()));
                response.addHeader("token", token);
                return Result.success(Code.BUSINESS_IDENTIFY_VERIFY_SUCCESS, teacher);
            }
            case RecUser.ROLE_STUDENT -> {
//                StudentForShowDTO studentForShowDTO = userManagerService.selectStudentByAccount(user.getAccount());
                User student=User.builder()
                        .id(user.getId())
                        .account(user.getAccount())
                        .name(user.getName())
                        .phone(user.getPhone())
                        .role(user.getRole())
                        .course(user.getCourse())
                        .stuMajorId(user.getStuMajorId())
                        .teaAdmCollegeId(user.getTeaAdmCollegeId()).build();

                String token = jwtComponent.encode(Map.of("uid", student.getId(), "role", student.getRole()));
                response.addHeader("token", token);
                return Result.success(Code.BUSINESS_IDENTIFY_VERIFY_SUCCESS, student);
            }
            default -> {
                return Result.error();
            }
        }
    }

    @Operation(summary = "注册",
            description = "无返回信息,注册完成后返回登录页面要求用户重新登录,注意仅学生可注册,其他的用户都由高级权限用户手动添加")
    @PostMapping("register")
    public Result register(@RequestBody InsertStudentDTO insertStudentDTO){
        userManagerService.insertStudent(insertStudentDTO);
        return Result.success();
    }

    @Operation(summary = "获取学院和专业",
            description = "传的是所有的学院和对应专业,在前端进行筛选后展示,可以用于学生注册选和学院管理员查看")
    @GetMapping("list-all-colleges-majors")
    public Result listAllCollegesAndMajor(){
        List<CollegeAndMajors> allCollegeAndMajors = basicDataService.selectAllCollegeAndMajors();
        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,allCollegeAndMajors);
    }

    @Operation(summary = "修改用户自己的密码",
            description = "用户修改自己的密码,系统直接获取用户id来修改,超级管理员不能修改")
    @PutMapping("change-self-password/{newPassword}")
    public Result changeSelfPassword(@PathVariable String newPassword, HttpServletRequest request){
        Long userId= (Long) jwtComponent.getData(request.getHeader("token"),"uid");
        if(userManagerService.selectUserById(userId).getRole().equals(RecUser.ROLE_ADMIN)){
            throw new BusinessException(Code.BUSINESS_IDENTIFY_NOT_VERIFY);
        }
        userManagerService.changeUserPassword(userId,newPassword);
        return Result.success(Code.BUSINESS_SQL_UPDATE_SUCCESS);
    }

    @Operation(summary = "打开文件")
    @GetMapping("open-file/{fileId}")
    public Result openFile(@PathVariable Long fileId,HttpServletResponse response) throws IOException {
        RecDoc doc=applyReviewService.existDoc(fileId);
        applyReviewService.openDoc(doc,response);
        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS);
    }

    @Operation(summary = "查看学生信息及终审记录")
    @GetMapping("find-student-all-message/{studentId}")
    public Result findStudentAllMessage(@PathVariable Long studentId){
        if(studentId==null)throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);
        StudentResp student=userManagerService.findStudentAllMessageById(studentId);
        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,student);
    }
}
