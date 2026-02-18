package com.morgan.recommendationdemo01.controller;

import com.morgan.recommendationdemo01.POJO.DO.RecUser;
import com.morgan.recommendationdemo01.POJO.DTO.*;
import com.morgan.recommendationdemo01.POJO.VO.Result;
import com.morgan.recommendationdemo01.POJO.node.TreeNode;
import com.morgan.recommendationdemo01.component.exception.BusinessException;
import com.morgan.recommendationdemo01.component.exception.Code;
import com.morgan.recommendationdemo01.service.*;
import com.morgan.recommendationdemo01.utils.UserIdHolder;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 学院管理员权限的用户可用的api接口
 */
@Slf4j
@RequestMapping("/api/college-admins/")
@RestController
@RequiredArgsConstructor
@CrossOrigin
public class CollegeAdminController {
    private final UserManagerService userManagerService;
    private final BasicDataService basicDataService;
    private final RuleConfigService ruleConfigService;
    private final ApplyReviewService applyReviewService;
    private final CourseService courseService;

    private void checkPermission(Long collegeId){
        Long collegeAdminCollege = userManagerService.selectCollegeIdByUserId(UserIdHolder.getUserId());
        if (!collegeId.equals(collegeAdminCollege)){throw new BusinessException(Code.BUSINESS_IDENTIFY_NOT_VERIFY);}
    }

    @Operation(summary = "给学院添加大类",
            description = "给学院添加大类,返回刚添加的大类信息")
    @PostMapping("add-broad/{name}")
    public Result addBroad(@PathVariable String name){
        if (name==null){throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);}
        Long collegeId= userManagerService.selectUserById(UserIdHolder.getUserId()).getTeaAdmCollegeId();
        checkPermission(collegeId);

        basicDataService.insertBroad(collegeId,name);
        return Result.success(Code.BUSINESS_SQL_INSERT_SUCCESS);
    }

    @Operation(summary = "删除大类",
            description = "删除前先检查,如果大类中有专业不允许删除")
    @DeleteMapping("delete-broad/{broadId}")
    public Result deleteBroad(@PathVariable Long broadId){
        checkPermission(basicDataService.selectBroadByBroadId(broadId).getCollegeId());

        basicDataService.deleteBroad(broadId);
        return Result.success(Code.BUSINESS_SQL_DELETE_SUCCESS);
    }

    @Operation(summary = "删除专业")
    @DeleteMapping("delete-major/{majorId}")
    public Result deleteMajor(@PathVariable Long majorId){
        checkPermission(basicDataService.selectCollegeIdByMajorId(majorId));

        basicDataService.deleteMajor(majorId);
        return Result.success(Code.BUSINESS_SQL_DELETE_SUCCESS);
    }

    @Operation(summary = "给大类添加专业",
            description = "给大类添加专业,返回刚添加的专业信息")
    @PostMapping("add-major/{broadId}/{name}")
    public Result addMajor(@PathVariable Long broadId,@PathVariable String name){
        if (broadId==null||name==null){throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);}
        checkPermission(basicDataService.selectBroadByBroadId(broadId).getCollegeId());

        basicDataService.insertMajor(broadId,name);
        return Result.success(Code.BUSINESS_SQL_INSERT_SUCCESS);
    }

    @Operation(summary = "给大类添加导员或给导员添加权限",
            description = "给某个大类添加导员,返回导员信息及其管辖大类")
    @PostMapping("add-teacher/{broadId}")
    public Result addTeacher(@RequestBody AdminReq newTeacher,@PathVariable Long broadId){
        if (newTeacher==null||broadId==null){throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);}
        checkPermission(basicDataService.selectBroadByBroadId(broadId).getCollegeId());
        userManagerService.insertTeacher(newTeacher,broadId);
        return Result.success(Code.BUSINESS_SQL_INSERT_SUCCESS);
    }

    @Operation(summary = "删除导员管辖某个大类的权限,如果导员一个权限也没有了就连导员一起删除")
    @DeleteMapping("delete-teacher-permission/{teacherId}/{broadId}")
    public Result deleteTeacherPermission(@PathVariable Long teacherId,@PathVariable Long broadId){
        checkPermission(userManagerService.selectUserById(teacherId).getTeaAdmCollegeId());

        userManagerService.deleteTeacherPermission(teacherId,broadId);
        return Result.success(Code.BUSINESS_SQL_DELETE_SUCCESS);
    }

    @Operation(summary = "删除导员")
    @DeleteMapping("delete-teacher/{teacherId}")
    public Result deleteTeacher(@PathVariable Long teacherId){
        checkPermission(userManagerService.selectCollegeIdByUserId(teacherId));

        userManagerService.deleteTeacher(teacherId);
        return Result.success(Code.BUSINESS_SQL_DELETE_SUCCESS);
    }

    @Operation(summary = "修改导员的信息")
    @PutMapping("change-teacher-message")
    public Result changeTeacherMessage(@RequestBody ChangeTeacherDTO changeTeacherDTO){
        checkPermission(userManagerService.selectCollegeIdByUserId(changeTeacherDTO.getId()));
        userManagerService.changeTeacher(changeTeacherDTO);
        return Result.success(Code.BUSINESS_SQL_UPDATE_SUCCESS);
    }

    @Operation(summary = "通过账号重置学生或导员密码")
    @PutMapping("reset-user-password/{account}")
    public Result resetAdminPassword(@PathVariable String account){
        RecUser user = userManagerService.selectByAccount(account);
        checkPermission(userManagerService.selectCollegeIdByUserId(user.getId()));

        userManagerService.resetUserPassword(user.getId());
        return Result.success(Code.BUSINESS_SQL_UPDATE_SUCCESS);
    }

    @Operation(summary = "根据账号查询用户基本信息",
            description = "用于重置密码时候确认用户信息")
    @GetMapping("find-user-message/{account}")
    public Result findUserMessageByAccount(@PathVariable String account){
        if (account==null){throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);}
        UserBasicMessageDTO user = userManagerService.selectBasicMessageByAccount(account);
        checkPermission(user.getTeaAdmCollegeId());

        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,user);
    }

//    @Operation(summary = "修改自己密码")
//    @PutMapping("change-password")
//    public Result changePassword(@RequestBody ChangePasswordDTO changePasswordDTO){
//        if (changePasswordDTO==null){throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);}
//        if (!UserIdHolder.getUserId().equals(changePasswordDTO.getId())){
//            throw new BusinessException(Code.BUSINESS_IDENTIFY_NOT_VERIFY);
//        }
//
//        userManagerService.changeUserPassword(changePasswordDTO);
//        return Result.success(Code.BUSINESS_SQL_UPDATE_SUCCESS);
//    }

//    @Operation(summary = "查询学院所有大类和每个大类的学生以及该大类的负责导员")
//    @GetMapping("select-broad-students")
//    public Result selectBroadAndStudents(){
//        Long collegeId=userManagerService.selectCollegeIdByUserId(UserIdHolder.getUserId());
//        List<BroadAndStudents> broadAndStudents = userManagerService.selectAllBroadAndStudentsByCollegeId(collegeId);
//        List<BroadAndStudentsAndTeacherDTO> broadAndStudentsAndTeacherDTO =userManagerService.selectAllTeacherByCollegeId(collegeId,broadAndStudents);
//        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,broadAndStudentsAndTeacherDTO);
//    }

    @Operation(summary = "查询学院所有大类和每个大类的专业")
    @GetMapping("list-broads-majors")
    public Result listBroadsAndMajors(){
        Long collegeId=userManagerService.selectCollegeIdByUserId(UserIdHolder.getUserId());
        List<BroadAndMajors> broadsAndMajors=userManagerService.selectAllBroadsAndMajorsByCollegeId(collegeId);
        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,broadsAndMajors);
    }

    @Operation(summary = "查询学院所有大类和每个大类的导员")
    @GetMapping("list-broads-teachers")
    public Result listBroadsAndTeachers(){
        Long collegeId=userManagerService.selectCollegeIdByUserId(UserIdHolder.getUserId());
        List<BroadAndTeachers> broadsAndTeachers=userManagerService.selectAllBroadsAndTeachersByCollegeId(collegeId);
        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,broadsAndTeachers);
    }

//    @Operation(summary = "查询学院所有的导员")
//    @GetMapping("select-all-teachers")
//    public Result selectAllTeachers(){
//        Long collegeId=userManagerService.selectCollegeIdByUserId(UserIdHolder.getUserId());
//        List<TeacherDTO> teachers=userManagerService.selectAllTeachersByCollegeId(collegeId);
//        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,teachers);
//    }


    @Operation(summary = "给大类添加指标点",
            description = "给大类添加指标点同时把指标点跟所有祖先节点的关系都记录")
    @PostMapping("add-node")
    public Result addNode(@RequestBody InsertNodeDTO insertNodeDTO){
        if (insertNodeDTO==null) {throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);}
        if(insertNodeDTO.getParentId()!=null){
            checkPermission(ruleConfigService.selectCollegeIdByNodeId(insertNodeDTO.getParentId()));
        }
        ruleConfigService.insertNode(insertNodeDTO);
        return Result.success(Code.BUSINESS_SQL_INSERT_SUCCESS);
    }

    @Operation(summary = "删除指标点",
            description = "删除指定的指标点并修改对应的层级关系")
    @DeleteMapping("delete-node/{nodeId}")
    public Result deleteNode(@PathVariable Long nodeId) {
        checkPermission(ruleConfigService.selectCollegeIdByNodeId(nodeId));

        ruleConfigService.deleteNode(nodeId);
        return Result.success(Code.BUSINESS_SQL_DELETE_SUCCESS);
    }

    @Operation(summary = "给大类添加分数规则",
            description = "给大类添加分数规则,每个项目的占比")
    @PostMapping("add-rules")
    public Result addRules(@RequestBody List<InsertRuleDTO> insertRuleDTOs){
        if (insertRuleDTOs==null) {throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);}
        checkPermission(basicDataService.selectBroadByBroadId(
                insertRuleDTOs.getFirst().getBroadId()).getCollegeId());

        ruleConfigService.insertRules(insertRuleDTOs);
        return Result.success(Code.BUSINESS_SQL_INSERT_SUCCESS);
    }

    @Operation(summary = "修改大类的名字")
    @PutMapping("change-broad-name/{broadId}/{name}")
    public Result changeBroadName(@PathVariable Long broadId, @PathVariable String name){
        if (broadId==null||name==null) {throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);}
        checkPermission(basicDataService.selectBroadByBroadId(broadId).getCollegeId());
        basicDataService.changeBroadById(broadId,name);
        return Result.success(Code.BUSINESS_SQL_UPDATE_SUCCESS);
    }

    @Operation(summary = "修改专业的名字")
    @PutMapping("change-major-name/{majorId}/{name}")
    public Result changeMajorName(@PathVariable Long majorId,@PathVariable String name){
        if (majorId==null||name==null) {throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);}
        checkPermission(basicDataService.selectCollegeIdByMajorId(majorId));
        basicDataService.changeMajorById(majorId,name);
        return Result.success(Code.BUSINESS_SQL_UPDATE_SUCCESS);
    }

    @Operation(summary = "删除大类的分数规则")
    @DeleteMapping("delete-rule/{broadId}")
    public Result deleteRules(@PathVariable Long broadId){
        checkPermission(basicDataService.selectBroadByBroadId(broadId).getCollegeId());

        ruleConfigService.deleteRulesByBroadId(broadId);
        return Result.success(Code.BUSINESS_SQL_DELETE_SUCCESS);
    }

    @Operation(summary = "查询大类的分数规则")
    @GetMapping("find-rules-of-broad/{broadId}")
    public Result findRulesOfBroad(@PathVariable Long broadId){
        checkPermission(basicDataService.selectBroadByBroadId(broadId).getCollegeId());

        List<RuleForShowDTO> ruleForShowDTOS = ruleConfigService.selectRulesByBroadId(broadId);
        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,ruleForShowDTOS);
    }

    @Operation(summary = "查询大类的指标表",
            description = "查询大类的指标表,以树型链表的形式传给前端")
    @GetMapping("list-all-nodes/{broadId}")
    public Result listAllNodes(@PathVariable Long broadId){
        checkPermission(basicDataService.selectBroadByBroadId(broadId).getCollegeId());

        List<TreeNode> tree=ruleConfigService.selectNodesByBroadId(broadId);
        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,tree);
    }

    @Operation(summary = "查询学院所有大类的分数规则和指标点表",
             description = "大类的指标点表以树型链表的形式传给前端")
    @GetMapping("list-all-broads-rules-nodes")
    public Result listAllBroadsAndRulesAndNodes(){
        Long collegeId = userManagerService.selectCollegeIdByUserId(UserIdHolder.getUserId());
        List<BroadAndRulesAndNodes> broadsAndRulesAndNodes = ruleConfigService.getAllBroadsAndRulesAndNodes(collegeId);
        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,broadsAndRulesAndNodes);
    }

//    @Operation(summary = "按大类id获取大类的专业")
//    @GetMapping("find-majors-by-broadId/{broadId}")
//    public Result selectMajorsByBroadId(@PathVariable Long broadId){
//        checkPermission(basicDataService.selectBroadByBroadId(broadId).getCollegeId());
//
//        List<MajorForShowDTO> majors=basicDataService.selectMajorsByBroadId(broadId);
//        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,majors);
//    }
//
//    @Operation(summary = "查询某个大类的所有学生")
//    @GetMapping("find-students-in-broad/{broadId}")
//    public Result findStudentsInBroad(@PathVariable Long broadId){
//        checkPermission(basicDataService.selectBroadByBroadId(broadId).getCollegeId());
//        List<StudentResp> students=userManagerService.findStudentsByBroadId(broadId);
//        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,students);
//    }

    @Operation(summary = "查询某个专业的所有学生")
    @GetMapping("list-students-in-major/{majorId}")
    public Result listStudentsInMajor(@PathVariable Long majorId){
        checkPermission(basicDataService.selectCollegeIdByMajorId(majorId));
        List<StudentResp> students=userManagerService.findStudentsByMajorId(majorId);
        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,students);
    }

    @Operation(summary = "查询某个学生的申请记录和材料")
    @GetMapping("find-student-applies/{studentId}")
    public Result findStudentAndApplies(@PathVariable Long studentId){
        checkPermission(userManagerService.selectCollegeIdByUserId(studentId));

        StudentForShowDTO studentForShowDTO=userManagerService.selectStudentById(studentId);
        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,studentForShowDTO);
    }

//    @Operation(summary = "查询指定学生的指定申请和申请的文件材料")
//    @GetMapping("find-apply-docs/{nodeId}/{userId}")
//    public Result findApplyAndDocs(@PathVariable Long nodeId,@PathVariable Long userId){
//        checkPermission(ruleConfigService.selectCollegeIdByNodeId(nodeId));
//        ApplyAndDocs applyAndDocs=applyReviewService.selectApplyAndDocsByNodeIdAndUserId(nodeId,userId);
//        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,applyAndDocs);
//    }

    @Operation(summary = "修改指标点(名字/最高得分/最大子项/描述")
    @PostMapping("change-node")
    public Result changeNode(@RequestBody NodeForShowDTO nodeForShowDTO){
        if(nodeForShowDTO==null||
                nodeForShowDTO.getName()==null||
                nodeForShowDTO.getId()==null||
                nodeForShowDTO.getMaxCount()==null||
        nodeForShowDTO.getMaxCourse()==null)throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);
        checkPermission(ruleConfigService.selectCollegeIdByNodeId(nodeForShowDTO.getId()));
        ruleConfigService.changeNode(nodeForShowDTO);
        return Result.success(Code.BUSINESS_SQL_UPDATE_SUCCESS);
    }

    @Operation(summary = "给学生申请打分")
    @PostMapping("submit-apply")
    public Result submitApply(@RequestBody ApplyScoreDTO applyScoreDTO){
        if (applyScoreDTO==null) {throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);}
        checkPermission(basicDataService.selectBroadByBroadId(
                applyReviewService.selectBroadIdByApplyId(applyScoreDTO.getApplyId())).getCollegeId());
        if(applyReviewService.isReviewed(applyScoreDTO.getApplyId())){throw new BusinessException(Code.BUSINESS_IS_REVIEWED);}
        applyReviewService.changeApplyCourse(applyScoreDTO,UserIdHolder.getUserId());
        return Result.success(Code.BUSINESS_SQL_UPDATE_SUCCESS);
    }

    @Operation(summary = "修改申请的审核状态")
    @PostMapping("change-apply-status/{applyId}")
    public Result changeApplyStatus(@PathVariable Long applyId){
        if (applyId==null) {throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);}
        checkPermission(basicDataService.selectBroadByBroadId(
                applyReviewService.selectBroadIdByApplyId(applyId)).getCollegeId());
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
        checkPermission(userManagerService.selectCollegeIdByUserId(studentId));

        applyReviewService.toUnverified(studentId);
        return Result.success(Code.BUSINESS_SQL_UPDATE_SUCCESS);
    }

//    @Operation(summary = "进行终审裁定")
//    @PostMapping("final-score")
//    public Result finalScore(@RequestBody VerifiedReq verifiedReq){
//        if(verifiedReq==null||verifiedReq.getId()==null||verifiedReq.getScore()==null){
//            throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);}
//        checkPermission(userManagerService.selectCollegeIdByUserId(verifiedReq.getId()));
//        courseService.finalScore(verifiedReq);
//        return Result.success(Code.BUSINESS_SQL_UPDATE_SUCCESS);
//    }

    @Operation(summary = "进行终审裁定,接收专业所有学生的已排序数组,进行ranking的再赋值")
    @PostMapping("submit-final-score")
    public Result submitFinalScore(@RequestBody List<StudentResp> studentResps){
        if(studentResps==null||studentResps.isEmpty()){
            throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);}
        checkPermission(userManagerService.selectCollegeIdByUserId(studentResps.getFirst().getId()));
        courseService.finalScore(studentResps);
        return Result.success(Code.BUSINESS_SQL_UPDATE_SUCCESS);
    }
}
