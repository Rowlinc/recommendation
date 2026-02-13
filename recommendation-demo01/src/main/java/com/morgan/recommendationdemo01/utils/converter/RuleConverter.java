package com.morgan.recommendationdemo01.utils.converter;

import com.morgan.recommendationdemo01.POJO.DO.RecCountRule;
import com.morgan.recommendationdemo01.POJO.DTO.InsertRuleDTO;
import com.morgan.recommendationdemo01.POJO.DTO.RuleForShowDTO;
import org.springframework.stereotype.Component;

@Component
public class RuleConverter {
    public RecCountRule insertRuleToRule(InsertRuleDTO insertRuleDTO){
        if (insertRuleDTO==null) return null;
        return RecCountRule.builder()
                .name(insertRuleDTO.getName())
                .proportion(insertRuleDTO.getProportion())
                .broadId(insertRuleDTO.getBroadId())
                .description(insertRuleDTO.getDescription()).build();
    }

    public RuleForShowDTO ruleToRuleForShow(RecCountRule rule){
        if (rule==null) return null;
        return RuleForShowDTO.builder()
                .id(rule.getId())
                .name(rule.getName())
                .proportion(rule.getProportion())
                .broadId(rule.getBroadId())
                .description(rule.getDescription()).build();
    }
}
