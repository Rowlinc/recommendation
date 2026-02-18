package com.morgan.recommendationdemo01.repository;

import com.morgan.recommendationdemo01.POJO.DO.RecApply;
import com.morgan.recommendationdemo01.POJO.DTO.ApplyAndDocs;
import com.morgan.recommendationdemo01.utils.extractor.AppAndDocsExtractor;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RecApplyRepository extends CrudRepository<RecApply,Long> {
    @Query(value = """
            select
                a.id as apply_id, a.user_id as student_id, a.name as node_full_name, a.node_id as node_id
                , a.root_node_id as root_node_id, a.course as apply_course, a.status as apply_status
                , a.reject_reason as reject_reason, d.id as doc_id, d.name as doc_full_name, d.path as doc_save_path
            from rec_apply a left join rec_doc d on a.id=d.apply_id where a.user_id=:userId"""
            ,resultSetExtractorClass = AppAndDocsExtractor.class)
    List<ApplyAndDocs> selectApplyAndDocsByUserId(Long userId);
    @Query("select n.broad_id from rec_apply a join rec_node n on a.node_id=n.id where a.id=:applyId")
    Long selectBroadIdByApplyId(Long applyId);
    @Modifying
    @Query("update rec_apply set course=:#{#apply.course},status=:#{#apply.status},reject_reason=:#{#apply.rejectReason} where id=:#{#apply.id}")
    int changeApplyCourseById(RecApply apply);
//    @Query("""
//             select
//                 a.name as apply_node_name, c.name as college_name, b.name as broad_name,
//                 m.name as major_name, u.account as student_account, u.name as student_name
//             from rec_apply a
//             join rec_user u on a.user_id=u.id
//             join rec_major m on u.stu_major_id=m.id
//             join rec_broad b on m.broad_id=b.id
//             join rec_college c on b.college_id=c.id
//             where a.id=:#{#applyId}""")
//    InsertDocMessageDTO selectApplyMessageByApplyId(Long applyId);
    @Query("select user_id from rec_apply where id=:applyId")
    Long selectUserIdByApplyId(Long applyId);
    @Modifying
    @Query("delete from rec_apply where id=:applyId")
    int deleteApplyById(Long applyId);

    @Query("""
             select concat_ws('/',c.name,b.name,m.name,concat_ws('-',u.name,u.account),a.id)
             from rec_apply a join rec_user u on a.user_id=u.id
             join rec_major m on u.stu_major_id=m.id
             join rec_broad b on m.broad_id=b.id
             join rec_college c on b.college_id=c.id
             where a.id=:applyId and u.role='student'
             """)
    String findDocDirectoryByApplyId(Long applyId);
    @Query("select * from rec_apply where id=:applyId")
    RecApply findApplyById(Long applyId);

    @Modifying
    @Query("update rec_apply set status='reviewing',reject_reason=null where id=:applyId and status='rejected'")
    void updateToReviewingIfRejected(Long applyId);

//    @Query(value = """
//           select a.id as apply_id,a.user_id as user_id, a.node_id as node_id,a.root_node_id as root_node_id
//           ,a.name as apply_name,a.course as apply_course,a.status as apply_status,a.reject_reason as apply_reject_reason
//           ,d.id as doc_id, d.name as doc_name,d.path as doc_path
//           from rec_apply a left join rec_doc d on a.id=d.apply_id
//           where a.node_id=:nodeId and a.user_id=:userId""",resultSetExtractorClass = ApplyAndDocsExtractor.class)
//    ApplyAndDocs selectApplyAndDocsByNodeIdAndUserId(Long nodeId,Long userId);

    @Modifying
    @Query("update rec_apply set status='reviewing',course=null where id=:applyId")
    int toReviewing(Long applyId);

    @Query("select * from rec_apply where user_id=:userId and node_id=:nodeId")
    RecApply selectApplyByUserIdAndNodeId(Long userId,Long nodeId);
}

