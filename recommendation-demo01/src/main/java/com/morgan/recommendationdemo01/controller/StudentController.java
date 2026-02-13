package com.morgan.recommendationdemo01.controller;

import com.morgan.recommendationdemo01.POJO.DTO.*;
import com.morgan.recommendationdemo01.POJO.VO.Result;
import com.morgan.recommendationdemo01.POJO.node.TreeNode;
import com.morgan.recommendationdemo01.component.exception.BusinessException;
import com.morgan.recommendationdemo01.component.exception.Code;
import com.morgan.recommendationdemo01.service.ApplyReviewService;
import com.morgan.recommendationdemo01.service.RuleConfigService;
import com.morgan.recommendationdemo01.service.UserManagerService;
import com.morgan.recommendationdemo01.utils.UserIdHolder;
import com.sun.source.tree.Tree;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 学生权限可以使用的api接口
 */
@RequestMapping("/api/students/")
@RestController
@RequiredArgsConstructor
@CrossOrigin
public class StudentController {
    private final UserManagerService userManagerService;
    private final RuleConfigService ruleConfigService;
    private final ApplyReviewService applyReviewService;

    private void checkPermission(Long broadId){
        Long studentBroad = userManagerService.selectBroadIdsByUserId(UserIdHolder.getUserId()).getFirst();
        if (!studentBroad.equals(broadId)){throw new BusinessException(Code.BUSINESS_IDENTIFY_NOT_VERIFY);}
    }

    @Operation(summary = "添加申请",
            description = "添加一条申请")
    @PostMapping("insert-apply/{nodeId}")
    public Result insertApply(@PathVariable Long nodeId){
        checkPermission(ruleConfigService.selectBroadIdByNodeId(nodeId));

        ApplyForShowDTO apply=applyReviewService.insertApply(UserIdHolder.getUserId(),nodeId);
        return Result.success(Code.BUSINESS_SQL_INSERT_SUCCESS,apply);
    }

    @Operation(summary = "获取某个一级指标点下的所有的指标点,以树形链表的形式送给前端",
            description = "用于学生添加申请时")
    @GetMapping("find-all-node/{rootId}")
    public Result findAllNodes(@PathVariable Long rootId){
        Long broadId=ruleConfigService.selectBroadIdByNodeId(rootId);
        checkPermission(broadId);

        TreeNode sonTree=ruleConfigService.getSonNodes(broadId,rootId);
        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,sonTree);
    }

    /**
     * 有问题,后面需要修改
     */
    @Operation(summary = "添加一项材料",
            description = "添加一项材料,注意是文件材料,不是用json传的")
    @PostMapping("insert-doc")
    public Result insertDoc(@RequestBody InsertDocDTO insertDocDTO){
        if (insertDocDTO==null){throw new BusinessException(Code.BUSINESS_SQL_LACK_DATA);}
        checkPermission(applyReviewService.selectBroadIdByApplyId(insertDocDTO.getApplyId()));

        applyReviewService.insertDoc(insertDocDTO);
        return Result.success(Code.BUSINESS_SQL_INSERT_SUCCESS);
    }

    @Operation(summary = "获取第一级指标点",
            description = "先获取第一级指标点,以及第一级指标点下所有的申请")
    @GetMapping("find-root-and-apply")
    public Result selectRootAndApply(){
        Long studentId=UserIdHolder.getUserId();
        List<RootNodeDTO> rootNodeDTOS = userManagerService.selectRootNodeAndApplyByStudentId(studentId);
        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,rootNodeDTOS);
    }

    @Operation(summary = "获取某个申请的打分记录")
    @GetMapping("select-apply-score-history/{applyId}")
    public Result selectScoreHistory(@PathVariable Long applyId){
        if(!applyReviewService.selectUserIdByApplyId(applyId).equals(UserIdHolder.getUserId())){
            throw new BusinessException(Code.BUSINESS_IDENTIFY_NOT_VERIFY);
        }

        List<HistoryForShowDTO> history = applyReviewService.selectHistoryByApplyId(applyId);
        return Result.success(Code.BUSINESS_SQL_GET_SUCCESS,history);
    }

    @Operation(summary = "获取某条申请下的所有材料")
    @GetMapping("find-docs/{applyId}")
    public Result selectDocs(@PathVariable Long applyId){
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
}
