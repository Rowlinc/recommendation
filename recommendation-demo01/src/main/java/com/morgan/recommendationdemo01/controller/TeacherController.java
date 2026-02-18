package com.morgan.recommendationdemo01.controller;

import com.morgan.recommendationdemo01.POJO.DO.RecUser;
import com.morgan.recommendationdemo01.POJO.DTO.ApplyScoreDTO;
import com.morgan.recommendationdemo01.POJO.DTO.BroadAndStudents;
import com.morgan.recommendationdemo01.POJO.DTO.StudentForShowDTO;
import com.morgan.recommendationdemo01.POJO.VO.Result;
import com.morgan.recommendationdemo01.component.exception.BusinessException;
import com.morgan.recommendationdemo01.component.exception.Code;
import com.morgan.recommendationdemo01.service.ApplyReviewService;
import com.morgan.recommendationdemo01.service.UserManagerService;
import com.morgan.recommendationdemo01.utils.UserIdHolder;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 拥有导员权限的用户可以使用的api接口
 */
@RequestMapping("/api/teachers/")
@RestController
@RequiredArgsConstructor
@CrossOrigin
public class TeacherController {
    private final UserManagerService userManagerService;
    private final ApplyReviewService applyReviewService;

    //权限检查,检查要检查的大类是否在导员的管辖大类中
    private void checkPermission(Long broad){
        List<Long> teacherBroads = userManagerService.selectBroadIdsByUserId(UserIdHolder.getUserId());
        boolean result=false;
        for (Long tempBroad:teacherBroads){
            if (tempBroad.equals(broad)){
                result=true;
                break;
            }
        }
        if (!result){throw new BusinessException(Code.BUSINESS_IDENTIFY_NOT_VERIFY);}
    }


    @Operation(summary = "查询管辖的所有大类和每个大类的学生")
    @GetMapping("select-broad-students")
    public Result selectBroadAndStudents(){
        Long teacherId=UserIdHolder.getUserId();
        List<BroadAndStudents> broadAndStudents = userManagerService.selectAllBroadAndStudentsByTeacherId(teacherId);
        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,broadAndStudents);
    }

    @Operation(summary = "查询某个学生的申请记录和材料")
    @GetMapping("select-student-apply/{studentId}")
    public Result selectStudentAndApply(@PathVariable Long studentId){
        Long studentBroad = userManagerService.selectBroadIdsByUserId(studentId).getFirst();
        checkPermission(studentBroad);

        StudentForShowDTO studentForShowDTO=userManagerService.selectStudentById(studentId);
        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,studentForShowDTO);
    }

    @Operation(summary = "给学生的申请打分",
            description = "给学生的申请打分,不合格的驳回,打分记录要存档")
    @PutMapping("give-score")
    public Result giveScore(@RequestBody ApplyScoreDTO applyScoreDTO){
        if (applyScoreDTO==null) {throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);}
        Long applyBroad=applyReviewService.selectBroadIdByApplyId(applyScoreDTO.getApplyId());
        checkPermission(applyBroad);
        if(applyReviewService.isReviewed(applyScoreDTO.getApplyId())){throw new BusinessException(Code.BUSINESS_IS_REVIEWED);}

        applyReviewService.changeApplyCourse(applyScoreDTO, UserIdHolder.getUserId());
        return Result.success(Code.BUSINESS_SQL_UPDATE_SUCCESS);
    }

    @Operation(summary = "根据账号查询用户基本信息")
    @PostMapping("select-message")
    public Result selectMessageByAccount(@RequestBody String account){
        if (account==null){throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);}
        RecUser user = userManagerService.selectByAccount(account);
        checkPermission(userManagerService.selectBroadIdsByUserId(user.getId()).getFirst());

        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,user);
    }

}
