package com.morgan.recommendationdemo01.controller;

import com.morgan.recommendationdemo01.POJO.DO.RecUser;
import com.morgan.recommendationdemo01.POJO.DTO.*;
import com.morgan.recommendationdemo01.POJO.VO.Result;
import com.morgan.recommendationdemo01.component.exception.BusinessException;
import com.morgan.recommendationdemo01.component.exception.Code;
import com.morgan.recommendationdemo01.service.BasicDataService;
import com.morgan.recommendationdemo01.service.UserManagerService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 拥有超级管理员权限的用户可以使用的api接口
 */
@RequestMapping("/api/super-admins/")
@RestController
@RequiredArgsConstructor
@CrossOrigin
public class SuperAdminController {
    private final BasicDataService basicDataService;
    private final UserManagerService userManagerService;

    @Operation(summary = "添加学院",
            description = "添加学院,返回值是刚添加的学院信息")
    @PostMapping("insert-college")
    public Result insertCollege(@RequestBody InsertCollegeDTO college){
        if (college==null) {throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);}
        CollegeForShowDTO collegeForShowDTO= basicDataService.insertCollege(college);
        return Result.success(Code.BUSINESS_SQL_INSERT_SUCCESS,collegeForShowDTO);
    }

    @Operation(summary = "删除学院",
            description = "按学院id删除学院,返回值是删除是否成功")
    @DeleteMapping("delete-college/{collegeId}")
    public Result deleteCollege(@PathVariable Long collegeId){
        basicDataService.deleteCollegeById(collegeId);
        return Result.success(Code.BUSINESS_SQL_DELETE_SUCCESS);
    }

    @Operation(summary = "修改学院",
            description = "修改学院的名称")
    @PutMapping("change-college-name")
    public Result changeCollegeName(@RequestBody CollegeForShowDTO collegeForShowDTO){
        if (collegeForShowDTO==null) {throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);}
        CollegeForShowDTO collegeBack = basicDataService.changeCollegeById(collegeForShowDTO);
        return Result.success(Code.BUSINESS_SQL_UPDATE_SUCCESS,collegeBack);
    }

    @Operation(summary = "获取所有学院信息",
            description = "学院信息也包括学院管理员的信息")
    @GetMapping("select-all-college")
    public Result selectAllCollege(){
        List<CollegeAndAdmin> colleges=basicDataService.selectAllCollegeAndAdmin();
        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,colleges);
    }

    @Operation(summary = "添加学院管理员",
            description = "给学院添加管理员,返回的是刚添加的学院管理员的信息")
    @PostMapping("insert-admin-to-college")
    public Result insertAdminToCollege(@RequestBody InsertCollegeAdminDTO insertCollegeAdminDTO){
        System.out.println(insertCollegeAdminDTO);
        if (insertCollegeAdminDTO==null) {throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);}
        CollegeAdminForShowDTO collegeAdmin = userManagerService.insertCollegeAdmin(insertCollegeAdminDTO);
        return Result.success(Code.BUSINESS_SQL_INSERT_SUCCESS,collegeAdmin);
    }

    @Operation(summary = "更换学院管理员",
            description = "给学院更换管理员,返回的是新的的学院管理员的信息")
    @PostMapping("change-college-admin")
    public Result changeAdminToCollege(@RequestBody InsertCollegeAdminDTO insertCollegeAdminDTO){
        if (insertCollegeAdminDTO==null) {throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);}
        CollegeAdminForShowDTO collegeAdmin = userManagerService.changeCollegeAdmin(insertCollegeAdminDTO);
        return Result.success(Code.BUSINESS_SQL_UPDATE_SUCCESS,collegeAdmin);
    }

    @Operation(summary = "删除某个学院管理员")
    @DeleteMapping("delete-college-admin/{collegeAdminId}")
    public Result deleteCollegeAdmin(@PathVariable Long collegeAdminId){
        if(!userManagerService.selectUserById(collegeAdminId).getRole().equals(RecUser.ROLE_COADMIN)){
            throw new BusinessException(Code.BUSINESS_IDENTIFY_NOT_VERIFY);
        }
        userManagerService.deleteUser(collegeAdminId);
        return Result.success(Code.BUSINESS_SQL_DELETE_SUCCESS);
    }

    @Operation(summary = "重置学院管理员密码",
            description = "由于学院管理员数量少,要重置的找到学院点击对应管理员即可,不用输入account")
    @PutMapping("reset-admin-password/{collegeAdminId}")
    public Result resetAdminPassword(@PathVariable Long collegeAdminId){
        if(!userManagerService.selectUserById(collegeAdminId).getRole().equals(RecUser.ROLE_COADMIN)){
            throw new BusinessException(Code.BUSINESS_IDENTIFY_NOT_VERIFY);
        }

        userManagerService.resetUserPassword(collegeAdminId);
        return Result.success(Code.BUSINESS_SQL_UPDATE_SUCCESS);
    }

}
