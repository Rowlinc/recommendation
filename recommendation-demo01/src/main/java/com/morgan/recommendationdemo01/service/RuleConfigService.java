package com.morgan.recommendationdemo01.service;

import com.morgan.recommendationdemo01.POJO.DTO.*;
import com.morgan.recommendationdemo01.POJO.node.TreeNode;
import org.w3c.dom.Node;

import java.util.List;

public interface RuleConfigService {
    Long selectCollegeIdByNodeId(Long nodeId);

    Long selectBroadIdByNodeId(Long nodeId);

    void insertNode(InsertNodeDTO insertNodeDTO);

    void deleteNode(Long nodeId);

    void insertRules(List<InsertRuleDTO> insertRuleDTOs);

    List<RuleForShowDTO> selectRulesByBroadId(Long broadId);

    List<TreeNode> selectNodesByBroadId(Long broadId);

    List<BroadAndRulesAndNodes> getAllBroadsAndRulesAndNodes(Long collegeId);

    TreeNode getSonNodes(Long broadId,Long rootId);

    void deleteRulesByBroadId(Long broadId);

    void changeNode(NodeForShowDTO nodeForShowDTO);
}
