package com.morgan.recommendationdemo01.controller;

import com.morgan.recommendationdemo01.POJO.DTO.*;
import com.morgan.recommendationdemo01.POJO.VO.Result;
import com.morgan.recommendationdemo01.POJO.node.TreeNode;
import com.morgan.recommendationdemo01.component.exception.BusinessException;
import com.morgan.recommendationdemo01.component.exception.Code;
import com.morgan.recommendationdemo01.service.*;
import com.morgan.recommendationdemo01.utils.UserIdHolder;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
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
    private final BasicDataService basicDataService;
    private final RuleConfigService ruleConfigService;
    private final CourseService courseService;

    //权限检查,检查要检查的大类是否在导员的管辖大类中
    private void checkPermission(Long broadId){
        List<Long> teacherBroads = userManagerService.selectBroadIdsByUserId(UserIdHolder.getUserId());
        boolean result=false;
        for (Long tempBroad:teacherBroads){
            if (tempBroad.equals(broadId)){
                result=true;
                break;
            }
        }
        if (!result){throw new BusinessException(Code.BUSINESS_IDENTIFY_NOT_VERIFY);}
    }


//    @Operation(summary = "查询管辖的所有大类和每个大类的学生")
//    @GetMapping("select-broad-students")
//    public Result selectBroadAndStudents(){
//        Long teacherId=UserIdHolder.getUserId();
//        List<BroadAndStudents> broadAndStudents = userManagerService.selectAllBroadAndStudentsByTeacherId(teacherId);
//        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,broadAndStudents);
//    }
//
//    @Operation(summary = "查询某个学生的申请记录和材料")
//    @GetMapping("select-student-apply/{studentId}")
//    public Result selectStudentAndApply(@PathVariable Long studentId){
//        Long studentBroad = userManagerService.selectBroadIdsByUserId(studentId).getFirst();
//        checkPermission(studentBroad);
//
//        StudentForShowDTO studentForShowDTO=userManagerService.selectStudentById(studentId);
//        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,studentForShowDTO);
//    }
//
//    @Operation(summary = "给学生的申请打分",
//            description = "给学生的申请打分,不合格的驳回,打分记录要存档")
//    @PutMapping("give-score")
//    public Result giveScore(@RequestBody ApplyScoreDTO applyScoreDTO){
//        if (applyScoreDTO==null) {throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);}
//        Long applyBroad=applyReviewService.selectBroadIdByApplyId(applyScoreDTO.getApplyId());
//        checkPermission(applyBroad);
//        if(applyReviewService.isReviewed(applyScoreDTO.getApplyId())){throw new BusinessException(Code.BUSINESS_IS_REVIEWED);}
//
//        applyReviewService.changeApplyCourse(applyScoreDTO, UserIdHolder.getUserId());
//        return Result.success(Code.BUSINESS_SQL_UPDATE_SUCCESS);
//    }
//
//    @Operation(summary = "根据账号查询用户基本信息")
//    @PostMapping("select-message")
//    public Result selectMessageByAccount(@RequestBody String account){
//        if (account==null){throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);}
//        RecUser user = userManagerService.selectByAccount(account);
//        checkPermission(userManagerService.selectBroadIdsByUserId(user.getId()).getFirst());
//
//        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,user);
//    }

    @Operation(summary = "查询管辖的大类和大类下的专业")
    @GetMapping("list-broads-majors")
    public Result listBroadsAndMajors(){
        Long userId = UserIdHolder.getUserId();
        List<BroadAndMajors> broadAndMajors = basicDataService.selectBroadsAndMajorsByUserId(userId);
        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,broadAndMajors);
    }

    @Operation(summary = "查询某个专业的所有学生")
    @GetMapping("list-students-in-major/{majorId}")
    public Result listStudentsInMajor(@PathVariable Long majorId){
        checkPermission(basicDataService.selectBroadIdByMajorId(majorId));
        List<StudentResp> students=userManagerService.findStudentsByMajorId(majorId);
        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,students);
    }

    @Operation(summary = "查询大类的指标表",
            description = "查询大类的指标表,以树型链表的形式传给前端")
    @GetMapping("list-all-nodes/{broadId}")
    public Result listAllNodes(@PathVariable Long broadId){
        checkPermission(broadId);

        List<TreeNode> tree=ruleConfigService.selectNodesByBroadId(broadId);
        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,tree);
    }

    @Operation(summary = "查询某个学生的申请记录和材料")
    @GetMapping("find-student-applies-docs/{studentId}")
    public Result findStudentAndAppliesAndDocs(@PathVariable Long studentId){
        checkPermission(userManagerService.selectBroadIdsByUserId(studentId).getFirst());

        StudentForShowDTO studentForShowDTO=userManagerService.selectStudentById(studentId);
        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,studentForShowDTO);
    }

    @Operation(summary = "查询大类的分数规则")
    @GetMapping("list-rules/{broadId}")
    public Result listRules(@PathVariable Long broadId){
        checkPermission(broadId);

        List<RuleForShowDTO> ruleForShowDTOS = ruleConfigService.selectRulesByBroadId(broadId);
        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,ruleForShowDTOS);
    }

    @Operation(summary = "修改某条申请审核状态")
    @PostMapping("change-apply-status/{applyId}")
    public Result changeApplyStatus(@PathVariable Long applyId){
        if (applyId==null) {throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);}
        checkPermission(applyReviewService.selectBroadIdByApplyId(applyId));

        if(!applyReviewService.isReviewed(applyId)){
            return Result.error("当前可以直接评分,无需修改审核状态");
        }
        applyReviewService.toReviewing(applyId);
        return Result.success(Code.BUSINESS_SQL_UPDATE_SUCCESS);
    }

    @Operation(summary = "修改终审状态")
    @PostMapping("change-verified/{studentId}")
    public Result changeVerified(@PathVariable Long studentId){
        if(studentId==null) {throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);}
        checkPermission(userManagerService.selectBroadIdsByUserId(studentId).getFirst());

        applyReviewService.toUnverified(studentId);
        return Result.success(Code.BUSINESS_SQL_UPDATE_SUCCESS);
    }

    @Operation(summary = "进行终审裁定,接收专业所有学生的已排序数组,进行ranking的再赋值")
    @PostMapping("submit-final-score")
    public Result submitFinalScore(@RequestBody List<StudentResp> studentResps){
        if(studentResps==null||studentResps.isEmpty()){
            throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);}
        checkPermission(userManagerService.selectBroadIdsByUserId(studentResps.getFirst().getId()).getFirst());
        courseService.finalScore(studentResps);
        return Result.success(Code.BUSINESS_SQL_UPDATE_SUCCESS);
    }

    @Operation(summary = "给学生申请打分")
    @PostMapping("submit-apply")
    public Result submitApply(@RequestBody ApplyScoreDTO applyScoreDTO){
        if (applyScoreDTO==null) {throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);}
        checkPermission(applyReviewService.selectBroadIdByApplyId(applyScoreDTO.getApplyId()));
        if(applyReviewService.isReviewed(applyScoreDTO.getApplyId())){throw new BusinessException(Code.BUSINESS_IS_REVIEWED);}
        applyReviewService.changeApplyCourse(applyScoreDTO,UserIdHolder.getUserId());
        return Result.success(Code.BUSINESS_SQL_UPDATE_SUCCESS);
    }
}
