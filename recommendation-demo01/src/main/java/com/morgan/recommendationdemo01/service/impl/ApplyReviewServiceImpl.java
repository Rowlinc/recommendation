package com.morgan.recommendationdemo01.service.impl;

import com.morgan.recommendationdemo01.POJO.DO.*;
import com.morgan.recommendationdemo01.POJO.DTO.*;
import com.morgan.recommendationdemo01.component.exception.BusinessException;
import com.morgan.recommendationdemo01.component.exception.Code;
import com.morgan.recommendationdemo01.repository.RecApplyRepository;
import com.morgan.recommendationdemo01.repository.RecDocRepository;
import com.morgan.recommendationdemo01.repository.RecHistoryRepository;
import com.morgan.recommendationdemo01.repository.RecRelaRepository;
import com.morgan.recommendationdemo01.service.ApplyReviewService;
import com.morgan.recommendationdemo01.utils.converter.ApplyConvert;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 申请与审核服务
 * 负责管理学生申请和教师审核的service
 */
@Service
@RequiredArgsConstructor
public class ApplyReviewServiceImpl implements ApplyReviewService {
    private final RecApplyRepository applyRepository;
    private final RecHistoryRepository historyRepository;
    private final RecRelaRepository relaRepository;
    private final RecDocRepository docRepository;

    private final ApplyConvert applyConvert;

    /**
     * 根据申请id查询申请所在的大类id
     * @param applyId 申请id
     * @return 大类id
     */
    @Override
    public Long selectBroadIdByApplyId(Long applyId) {
        return applyRepository.selectBroadIdByApplyId(applyId);
    }

    /**
     * 给申请打分
     * 修改申请的分数和状态,同时把打分记录添加到历史表
     */
    @Transactional
    @Override
    public void changeApplyCourse(ApplyScoreDTO applyScoreDTO,Long teacherId) {
        RecApply recApply = applyConvert.applyScoreToApply(applyScoreDTO);
        if(applyRepository.changeApplyCourseById(recApply)==0){
            throw new BusinessException(Code.BUSINESS_SQL_FAIL_TO_UPDATE);
        }
        RecHistory history=RecHistory.builder()
                .applyId(applyScoreDTO.getApplyId())
                .userId(teacherId)
                .course(applyScoreDTO.getCourse())
                .suggestion(applyScoreDTO.getSuggestion()).build();
        historyRepository.save(history);
    }

    /**
     * 学生添加一条申请
     */
    @Override
    public ApplyForShowDTO insertApply(Long userId, Long nodeId) {
        List<String> names = relaRepository.selectAncestorNameByNodeIdDESC(nodeId);
        StringBuilder name1= new StringBuilder();
        for (String tempName:names){
            if (tempName!=null){
                name1.append(tempName);
            }
        }
        String name=name1.toString();
        Long rootNodeId = relaRepository.selectRootNodeIdByNodeId(nodeId);
        RecApply apply= RecApply.builder()
                .userId(userId)
                .nodeId(nodeId)
                .rootNodeId(rootNodeId)
                .name(name)
                .status(RecApply.STATUS_REVIEWING).build();
        apply=applyRepository.save(apply);
        return applyConvert.applyToApplyForShow(apply);
    }

    /**
     * 给申请添加材料文件
     * name:提交项全名称-学生文件名称
     * path:学院名/大类名/专业名/学生账户-学生姓名
     */
    @Transactional
    @Override
    public void insertDoc(InsertDocDTO insertDocDTO) {
        InsertDocMessageDTO insertDocMessageDTO = applyRepository.selectApplyMessageByApplyId(insertDocDTO.getApplyId());
        insertDocDTO.setDocName(insertDocMessageDTO.getApplyNodeName() +"-"+ insertDocDTO.getDocName());
        String path= insertDocMessageDTO.getCollegeName() + "/" +
                insertDocMessageDTO.getBroadName() + "/" +
                insertDocMessageDTO.getMajorName() + "/" +
                insertDocMessageDTO.getStudentAccount() + "-" +
                insertDocMessageDTO.getStudentName();
        RecDoc doc=RecDoc.builder()
                .applyId(insertDocDTO.getApplyId())
                .name(insertDocDTO.getDocName())
                .path(path).build();
        docRepository.save(doc);
        saveFile();
    }

    @Override
    public Long selectUserIdByApplyId(Long applyId) {
        return applyRepository.selectUserIdByApplyId(applyId);

    }

    /**
     * 获取申请项目打分记录
     */
    @Override
    public List<HistoryForShowDTO> selectHistoryByApplyId(Long applyId) {
        return historyRepository.selectScoreHistoryByApplyId(applyId);
    }

    /**
     * 获取申请项的文件
     */
    @Override
    public List<DocForShowDTO> selectDocsByApplyId(Long applyId) {
        return docRepository.selectDocsByApplyId(applyId);
    }

    /**
     * 删除某条申请
     */
    @Override
    public void deleteApply(Long applyId) {
        docRepository.deleteDocByApplyId(applyId);
        applyRepository.deleteApplyById(applyId);
    }

    /**
     * 保存文件到指定位置
     */
    private void saveFile(){}

}
