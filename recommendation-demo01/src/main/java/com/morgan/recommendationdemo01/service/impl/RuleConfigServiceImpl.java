package com.morgan.recommendationdemo01.service.impl;

import com.morgan.recommendationdemo01.POJO.DO.RecBroad;
import com.morgan.recommendationdemo01.POJO.DO.RecCountRule;
import com.morgan.recommendationdemo01.POJO.DO.RecNode;
import com.morgan.recommendationdemo01.POJO.DO.RecRela;
import com.morgan.recommendationdemo01.POJO.DTO.*;
import com.morgan.recommendationdemo01.POJO.node.TreeNode;
import com.morgan.recommendationdemo01.component.exception.BusinessException;
import com.morgan.recommendationdemo01.component.exception.Code;
import com.morgan.recommendationdemo01.repository.*;
import com.morgan.recommendationdemo01.service.RuleConfigService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 规则关系类服务
 * 负责管理推免规则,指标点层级配置
 */
@Service
@RequiredArgsConstructor
public class RuleConfigServiceImpl implements RuleConfigService {

    private final RecNodeRepository nodeRepository;
    private final RecRelaRepository relaRepository;
    private final RecCountRuleRepository ruleRepository;
    private final RecBroadRepository broadRepository;


    /**
     * 根据指标点id查询指标点所在学院id
     */
    @Override
    public Long selectCollegeIdByNodeId(Long nodeId){
        return nodeRepository.selectCollegeIdById(nodeId);
    }

    @Override
    public Long selectBroadIdByNodeId(Long nodeId) {
        return nodeRepository.selectBroadIdById(nodeId);
    }

    /**
     * 添加指标点及指标点的层级关系
     * 返回刚添加的指标点的信息
     */
    @Transactional
    @Override
    public void insertNode(InsertNodeDTO insertNodeDTO){
        RecNode node=RecNode.builder()
                .name(insertNodeDTO.getName())
                .maxCount(insertNodeDTO.getMaxCount())
                .maxCourse(insertNodeDTO.getMaxCourse())
                .broadId(insertNodeDTO.getBroadId())
                .description(insertNodeDTO.getDescription()).build();
        node  = nodeRepository.save(node);

        //添加完指标点之后添加指标点关系,若InsertNodeDTO的parentId为null说明没有父节点也就是这个节点是根节点,把他的parentId值赋值为0
        List<RecRela> relas=new ArrayList<>();
        if (insertNodeDTO.getParentId()==null){
            relas.add(RecRela.builder()
                    .nodeId(node.getId())
                    .ancestorId(0L)
                    .level(null)
                    .broadId(node.getBroadId()).build());
        }else {//创建新节点与祖先节点的rela(从父节点的rela中一个一个继承
            List<RecRela> relas1 = relaRepository.selectRelaByNodeId(insertNodeDTO.getParentId());
            for (RecRela rela: relas1){
                //父节点的父节点有0说明父节点为根节点,跳过祖先节点为0这条,继续根据父节点与自身的rela来制造新节点rela
                if (rela.getAncestorId().equals(0L)){
                    continue;
                }
                //新节点与 其父节点到父节点的祖先节点的距离 比父节点大1
                Byte level=rela.getLevel();
                if (rela.getLevel()!=null){
                    level++;
                }
                relas.add(RecRela.builder()
                        .nodeId(node.getId())
                        .ancestorId(rela.getAncestorId())
                        .broadId(rela.getBroadId())
                        .level(level).build());
            }
        }
        //创建新节点与自己的rela
        relas.add(RecRela.builder()
                .nodeId(node.getId())
                .ancestorId(node.getId())
                .broadId(node.getBroadId())
                .level((byte) 0).build());
        relaRepository.saveAll(relas);
    }

    /**
     * 删除节点
     * @param nodeId 要删除的节点id
     */
    @Transactional
    @Override
    public void deleteNode(Long nodeId) {
        if (nodeRepository.deleteNodeById(nodeId)==0){
            throw new BusinessException(Code.BUSINESS_SQL_FAIL_TO_DELETE);
        }
        boolean isRootNode=false;
        //找到的不是祖先节点为nodeId的rela,而是祖先节点为nodeId的节点的所有rela
        List<RecRela> relas = relaRepository.selectAllRelaByAncestorId(nodeId);
        List<RecRela> relas1 = relaRepository.selectRelaByNodeId(nodeId);
        for(RecRela rela: relas1){
            if(rela.getAncestorId().equals(0L)){
                isRootNode=true;
                break;
            }
        }
        for (RecRela rela : relas){
            if (rela.getAncestorId().equals(nodeId)){
                //level是子节点到要删除节点node的距离,其他的rela距离如果大于level说明与node父节点关联,需要修改level
                System.out.println("一");
                Byte level=rela.getLevel();
                System.out.println("二"+level);
                //如果要删除的节点node是根节点,当前节点距离node为1说明删除node之后当前节点就是新的根节点,需要额外添加一条标志rela
                if(isRootNode &&level==1){
                    relaRepository.save(RecRela.builder()
                            .nodeId(rela.getNodeId())
                            .ancestorId(0L)
                            .broadId(rela.getBroadId())
                            .level(null).build());
                }
                for (RecRela rela1:relas){
                    //不需要等于,因为等于那一条等下要直接删除
                    if (rela1.getNodeId().equals(rela.getNodeId())&&rela1.getLevel()>level){
                        System.out.println("三"+rela1.getLevel());
                        rela1.setLevel((byte) (rela1.getLevel()-1));
                    }
                }
            }
        }
        relaRepository.saveAll(relas);
        if(relaRepository.deleteNodeRelaAndSonRelaByNodeId(nodeId)==0){
            throw new BusinessException(Code.BUSINESS_SQL_FAIL_TO_DELETE);
        }
    }

    /**
     * 添加分数规则
     */
    @Transactional
    @Override
    public void insertRules(List<InsertRuleDTO> insertRuleDTOs) {
        List<RecCountRule> rules =new ArrayList<>();
        BigDecimal sum=new BigDecimal(0);
        for (InsertRuleDTO insertRuleDTO:insertRuleDTOs){
            rules.add(RecCountRule.builder()
                    .name(insertRuleDTO.getName())
                    .proportion(insertRuleDTO.getProportion())
                    .broadId(insertRuleDTO.getBroadId())
                    .description(insertRuleDTO.getDescription()).build());
            sum=sum.add(insertRuleDTO.getProportion());
        }
        if(sum.compareTo(BigDecimal.ONE)!=0){
            throw new BusinessException(Code.BUSINESS_SQL_FAIL_TO_INSERT);
        }
        ruleRepository.saveAll(rules);
    }

    /**
     * 查询大类的评分规则
     * @return 返回所有的评分项信息
     */
    @Override
    public List<RuleForShowDTO> selectRulesByBroadId(Long broadId){
        List<RecCountRule> recCountRules = ruleRepository.selectByBroadId(broadId);
        List<RuleForShowDTO> ruleForShowDTOs=new ArrayList<>();
        for (RecCountRule rule:recCountRules){
            ruleForShowDTOs.add(RuleForShowDTO.builder()
                    .id(rule.getId())
                    .name(rule.getName())
                    .proportion(rule.getProportion())
                    .broadId(rule.getBroadId())
                    .description(rule.getDescription()).build());
        }
        return ruleForShowDTOs;
    }

    /**
     * 查询指标点树
     * @param broadId 要查询的树所在的大类id
     * @return 根节点列表,所有子孙节点已经以树的形式存入了
     */
    @Override
    public List<TreeNode> selectNodesByBroadId(Long broadId) {
        List<TreeNode> treeNodeDTOS=relaRepository.selectTreeNodeByBroadId(broadId);
        //list转map用来快速的查找某个id对应的节点
        Map<Long,TreeNode> treeNodeMap=treeNodeDTOS.stream()
                .collect(Collectors.toMap(TreeNode::getId, Function.identity()));
        //根节点
        List<TreeNode> roots=new ArrayList<>();
        treeNodeDTOS.forEach(node-> {
                    //如果是根节点就存进根节点列表
                    if (node.getParentId().equals(0L)) {
                        roots.add(node);
                    } else {
                        TreeNode parent = treeNodeMap.get(node.getParentId());
                        if (parent != null) {
                            if (parent.getChildren()==null){
                                parent.setChildren(new ArrayList<>());
                            }
                            parent.getChildren().add(node);
                        }
                    }//如果不是根节点就存进父节点的子节点列表中
                }
        );
        return roots;
    }

    /**
     * 获取学院所有的大类和规则及指标点
     * @param collegeId
     * @return
     */
    @Override
    public List<BroadAndRulesAndNodes> getAllBroadsAndRulesAndNodes(Long collegeId) {
        List<RecBroad> recBroads = broadRepository.selectByCollegeId(collegeId);
        List<BroadAndRulesAndNodes> broads =new ArrayList<>();
        for(RecBroad broad: recBroads){
            BroadForShowDTO broadForShowDTO = BroadForShowDTO.builder()
                    .id(broad.getId())
                    .name(broad.getName())
                    .collegeId(broad.getCollegeId()).build();
            List<RuleForShowDTO> ruleForShowDTOS = selectRulesByBroadId(broadForShowDTO.getId());
            List<TreeNode> treeNodes = selectNodesByBroadId(broadForShowDTO.getId());
            BroadAndRulesAndNodes broadAndRulesAndNodes=BroadAndRulesAndNodes.builder()
                    .broad(broadForShowDTO)
                    .rules(ruleForShowDTOS)
                    .nodes(treeNodes).build();
            broads.add(broadAndRulesAndNodes);
        }
        return broads;
    }

    /**
     * 找到某个根节点的所有子节点,以树的方式返回
     */
    @Override
    public TreeNode getSonNodes(Long broadId,Long rootId){
        List<TreeNode> nodes=selectNodesByBroadId(broadId);
        TreeNode node=null;
        for (TreeNode tempNode :nodes){
            if (tempNode.getId().equals(rootId)){
                node=tempNode;
                break;
            }
        }
        if (node==null)throw BusinessException.builder().code(Code.BUSINESS_SQL_NODATA).build();
        return node;
    }


    /**
     * 删除大类的分数规则
     */
    public void deleteRulesByBroadId(Long broadId){
        if(ruleRepository.deleteRulesByBroadId(broadId)==0){
            throw new BusinessException(Code.BUSINESS_SQL_FAIL_TO_DELETE);
        }
    }

    /**
     * 修改节点
     * @param nodeForShowDTO
     */
    @Override
    public void changeNode(NodeForShowDTO nodeForShowDTO) {
        RecNode recNode = nodeRepository.selectNodeById(nodeForShowDTO.getId());
        recNode.setName(nodeForShowDTO.getName());
        recNode.setMaxCount(nodeForShowDTO.getMaxCount());
        recNode.setMaxCourse(nodeForShowDTO.getMaxCourse());
        recNode.setDescription(nodeForShowDTO.getDescription());
        nodeRepository.save(recNode);
    }

}
