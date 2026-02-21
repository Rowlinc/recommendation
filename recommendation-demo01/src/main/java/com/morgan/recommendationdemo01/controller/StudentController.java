package com.morgan.recommendationdemo01.controller;

import com.morgan.recommendationdemo01.POJO.DO.RecUser;
import com.morgan.recommendationdemo01.POJO.DTO.*;
import com.morgan.recommendationdemo01.POJO.VO.Result;
import com.morgan.recommendationdemo01.POJO.node.TreeNode;
import com.morgan.recommendationdemo01.component.exception.BusinessException;
import com.morgan.recommendationdemo01.component.exception.Code;
import com.morgan.recommendationdemo01.repository.RecApplyRepository;
import com.morgan.recommendationdemo01.repository.RecDocRepository;
import com.morgan.recommendationdemo01.service.ApplyReviewService;
import com.morgan.recommendationdemo01.service.RuleConfigService;
import com.morgan.recommendationdemo01.service.UserManagerService;
import com.morgan.recommendationdemo01.utils.UserIdHolder;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

/**
 * 学生权限可以使用的api接口
 */
@Slf4j
@RequestMapping("/api/students/")
@RestController
@RequiredArgsConstructor
@CrossOrigin
public class StudentController {
    private final UserManagerService userManagerService;
    private final RuleConfigService ruleConfigService;
    private final ApplyReviewService applyReviewService;
    private final RecDocRepository docRepository;
    private final RecApplyRepository applyRepository;

    private void checkPermission(Long broadId){
        Long studentBroad = userManagerService.selectBroadIdsByUserId(UserIdHolder.getUserId()).getFirst();
        if (!studentBroad.equals(broadId)){throw new BusinessException(Code.BUSINESS_IDENTIFY_NOT_VERIFY);}
    }

    @Operation(summary = "添加申请",
            description = "添加一条申请")
    @PostMapping("add-apply/{nodeId}")
    public Result addApply(@PathVariable Long nodeId){
        checkPermission(ruleConfigService.selectBroadIdByNodeId(nodeId));

        applyReviewService.insertApply(UserIdHolder.getUserId(),nodeId);
        return Result.success(Code.BUSINESS_SQL_INSERT_SUCCESS);
    }

    @Operation(summary = "获取某个根指标点下的所有的指标点,以树形链表的形式送给前端",
            description = "用于学生添加申请时")
    @GetMapping("list-all-son-nodes/{rootId}")
    public Result listAllSonNodes(@PathVariable Long rootId){
        Long broadId=ruleConfigService.selectBroadIdByNodeId(rootId);
        checkPermission(broadId);

        TreeNode sonTree=ruleConfigService.getSonNodes(broadId,rootId);
        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,sonTree);
    }

    @Operation(summary = "获取第一级指标点",
            description = "先获取第一级指标点,以及第一级指标点下所有的申请")
    @GetMapping("list-roots-and-applies")
    public Result listRootsAndApplies(){
        System.out.println("获取一次");
        Long studentId=UserIdHolder.getUserId();
        List<RootNodeDTO> rootNodeDTOS = userManagerService.selectRootNodeAndApplyByStudentId(studentId);
        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,rootNodeDTOS);
    }

    //这条暂时没想好怎么用
    @Operation(summary = "获取某个申请的打分记录")
    @GetMapping("list-apply-score-histories/{applyId}")
    public Result listApplyScoreHistories(@PathVariable Long applyId){
        if(!applyReviewService.selectUserIdByApplyId(applyId).equals(UserIdHolder.getUserId())){
            throw new BusinessException(Code.BUSINESS_IDENTIFY_NOT_VERIFY);
        }

        List<HistoryForShowDTO> history = applyReviewService.selectHistoryByApplyId(applyId);
        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,history);
    }

    @Operation(summary = "获取某条申请下的所有材料")
    @GetMapping("list-docs-of-apply/{applyId}")
    public Result listDocsOfApply(@PathVariable Long applyId){
        if (!applyReviewService.selectUserIdByApplyId(applyId).equals(UserIdHolder.getUserId())){
            throw  new BusinessException(Code.BUSINESS_IDENTIFY_NOT_VERIFY);
        }

        List<DocForShowDTO> doc=applyReviewService.selectDocsByApplyId(applyId);
        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,doc);
    }

    @Operation(summary = "删除某条申请")
    @DeleteMapping("delete-apply/{applyId}")
    public Result deleteApply(@PathVariable Long applyId){
        if (!applyReviewService.selectUserIdByApplyId(applyId).equals(UserIdHolder.getUserId())){
            throw  new BusinessException(Code.BUSINESS_IDENTIFY_NOT_VERIFY);
        }

        applyReviewService.deleteApply(applyId);
        return Result.success(Code.BUSINESS_SQL_DELETE_SUCCESS);
    }

    @Operation(summary = "往某条申请上传一个文件")
    @PostMapping("add-doc/{applyId}")
    public Result addDoc(@PathVariable Long applyId, MultipartFile file) throws IOException {
        if(!(applyReviewService.selectUserIdByApplyId(applyId).equals(UserIdHolder.getUserId())&&
                userManagerService.selectUserById(UserIdHolder.getUserId()).getRole().equals(RecUser.ROLE_STUDENT))){
            throw new BusinessException(Code.BUSINESS_IDENTIFY_NOT_VERIFY);
        }
        applyReviewService.addDoc(applyId,file);
        return Result.success(Code.BUSINESS_SQL_INSERT_SUCCESS);
    }

    @Operation(summary = "删除某条材料")
    @DeleteMapping("delete-doc/{docId}")
    public Result deleteDoc(@PathVariable Long docId) throws IOException {
        if(!applyRepository.selectUserIdByApplyId(docRepository.findDocById(docId).getApplyId()).equals(UserIdHolder.getUserId())){
            throw new BusinessException(Code.BUSINESS_IDENTIFY_NOT_VERIFY);
        }
        log.warn("进入删除流程");
        applyReviewService.deleteDocById(docId);
        return Result.success(Code.BUSINESS_SQL_DELETE_SUCCESS);
    }
}
