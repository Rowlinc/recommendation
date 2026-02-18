package com.morgan.recommendationdemo01.utils.converter;

import com.morgan.recommendationdemo01.POJO.DO.RecApply;
import com.morgan.recommendationdemo01.POJO.DTO.ApplyScoreDTO;
import org.springframework.stereotype.Component;

/**
 * 类型转换器
 * 关联{@link RecApply}
 */
@Component
public class ApplyConvert {
    public RecApply applyScoreToApply(ApplyScoreDTO applyScoreDTO){
        if (applyScoreDTO==null) return null;
        RecApply apply = RecApply.builder()
                .id(applyScoreDTO.getApplyId())
                .course(applyScoreDTO.getCourse()).build();
        //等于0就是驳回了
        if (applyScoreDTO.getCourse()==0){
            apply.setStatus(RecApply.STATUS_REJECTED);
            apply.setRejectReason(applyScoreDTO.getSuggestion());
        }else {
            apply.setStatus(RecApply.STATUS_REVIEWED);
        }
        return apply;
    }
}
