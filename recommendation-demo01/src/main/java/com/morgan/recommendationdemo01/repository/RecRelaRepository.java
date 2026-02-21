package com.morgan.recommendationdemo01.repository;

import com.morgan.recommendationdemo01.POJO.DO.RecRela;
import com.morgan.recommendationdemo01.POJO.DTO.RootNodeDTO;
import com.morgan.recommendationdemo01.POJO.node.TreeNode;
import com.morgan.recommendationdemo01.utils.extractor.RootNodeAndApplyExtractor;
import com.morgan.recommendationdemo01.utils.extractor.TreeNodeExtractor;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecRelaRepository extends CrudRepository<RecRela,Long> {
    @Query("select * from rec_rela where node_id=:nodeId")
    List<RecRela> selectRelaByNodeId(Long nodeId);
    @Query("select r.* from rec_rela r join rec_rela r1 on r.node_id=r1.node_id where r1.ancestor_id=:ancestorId and r1.node_id!=:ancestorId")
    List<RecRela> selectAllRelaByAncestorId(Long ancestorId);
    //删除某个节点的对应的所有关系(包括该节点的关系和该节点为祖先节点的关系)
    @Modifying
    @Query("delete from rec_rela where node_id=:nodeId or ancestor_id=:nodeId")
    int deleteNodeRelaAndSonRelaByNodeId(Long nodeId);
    @Query(value = """
            select n.id,n.name,n.broad_id,n.max_count,n.max_course,n.description,r.ancestor_id
            from rec_rela r join rec_node n on r.node_id=n.id
            where n.broad_id=:broadId and (r.level=1 or r.level is null)"""
              ,resultSetExtractorClass = TreeNodeExtractor.class)
    List<TreeNode> selectTreeNodeByBroadId(Long broadId);
    @Query("select n.name from rec_rela r join rec_node n on r.ancestor_id=n.id where r.node_id=:nodeId order by r.level desc")
    List<String> selectAncestorNameByNodeIdDESC(Long nodeId);
    @Query("select ancestor_id from rec_rela where node_id=:nodeId and level=(select max(level) from rec_rela)")
    Long selectRootNodeIdByNodeId(Long nodeId);
    @Query(value = """
             select
                 n.id as root_node_id, n.name as root_node_name,a.user_id as user_id, a.id as apply_id, a.name as apply_name,
                 a.node_id as node_id, a.course as apply_course, a.status as apply_status,a.reject_reason as reject_reason
             from rec_rela r join rec_node n on r.node_id=n.id and r.ancestor_id=0
             left join rec_rela r1 on r.node_id=r1.ancestor_id
             left join rec_apply a on a.node_id=r1.node_id and a.user_id=:studentId
             where r.broad_id=:broadId"""
             ,resultSetExtractorClass = RootNodeAndApplyExtractor.class)
    List<RootNodeDTO> selectRootNodeAndApplyByBroadId(Long broadId,Long studentId);
}
