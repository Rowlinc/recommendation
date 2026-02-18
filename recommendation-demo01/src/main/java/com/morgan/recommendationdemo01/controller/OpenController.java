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
import com.morgan.recommendationdemo01.utils.UserIdHolder;
import com.morgan.recommendationdemo01.utils.converter.UserConverter;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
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
    private final UserConverter userConverter;
    private final BasicDataService basicDataService;
    private final ApplyReviewService applyReviewService;

    @Operation(summary = "登录接口",
            description = "返回刚刚登录的用户的基本信息并存储id和角色到token")
    @PostMapping("login")
    public Result login(@RequestBody UserLoginDTO userLoginDTO, HttpServletResponse response){
        RecUser user = userManagerService.login(userLoginDTO);
        switch (user.getRole()) {
            case RecUser.ROLE_ADMIN -> {
                SuperAdminForShowDTO superAdminForShowDTO = userConverter.userToSuperAdminForShow(user);
                String token = jwtComponent.encode(Map.of("uid", superAdminForShowDTO.getId(), "role", superAdminForShowDTO.getRole()));
                response.addHeader("token", token);
                return Result.success(Code.BUSINESS_IDENTIFY_VERIFY_SUCCESS, superAdminForShowDTO);
            }
            case RecUser.ROLE_COADMIN -> {
                CollegeAdminForShowDTO collegeAdminForShowDTO = userManagerService.selectCollegeAdminByAccount(userLoginDTO.getAccount());
                String token = jwtComponent.encode(Map.of("uid", collegeAdminForShowDTO.getId(), "role", collegeAdminForShowDTO.getRole()));
                response.addHeader("token", token);
                return Result.success(Code.BUSINESS_IDENTIFY_VERIFY_SUCCESS, collegeAdminForShowDTO);
            }
            case RecUser.ROLE_TEACHER -> {
                TeacherForShowDTO teacherForShowDTO = userManagerService.selectTeacherByAccount(user.getAccount());
                String token = jwtComponent.encode(Map.of("uid", teacherForShowDTO.getId(), "role", teacherForShowDTO.getRole()));
                response.addHeader("token", token);
                return Result.success(Code.BUSINESS_IDENTIFY_VERIFY_SUCCESS, teacherForShowDTO);
            }
            case RecUser.ROLE_STUDENT -> {
                StudentForShowDTO studentForShowDTO = userManagerService.selectStudentByAccount(user.getAccount());
                String token = jwtComponent.encode(Map.of("uid", studentForShowDTO.getId(), "role", studentForShowDTO.getRole()));
                response.addHeader("token", token);
                return Result.success(Code.BUSINESS_IDENTIFY_VERIFY_SUCCESS, studentForShowDTO);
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
    @GetMapping("get-all-collegeAndMajors")
    public Result selectAllCollegeAndMajor(){
        List<CollegeAndMajors> allCollegeAndMajors = basicDataService.selectAllCollegeAndMajors();
        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,allCollegeAndMajors);
    }

    @Operation(summary = "修改用户自己的密码",
            description = "用户修改自己的密码,系统直接获取用户id来修改,超级管理员不能修改")
    @PutMapping("change-self-password")
    public Result changeSelfPassword(@RequestBody String newPassword, HttpServletRequest request){
        Long userId= (Long) jwtComponent.getData(request.getHeader("token"),"uid");
        if(userManagerService.selectUserById(userId).getRole().equals(RecUser.ROLE_ADMIN)){
            throw new BusinessException(Code.BUSINESS_IDENTIFY_NOT_VERIFY);
        }
        userManagerService.changeUserPassword(
                ChangePasswordDTO.builder()
                        .id(userId)
                        .password(newPassword).build());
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
