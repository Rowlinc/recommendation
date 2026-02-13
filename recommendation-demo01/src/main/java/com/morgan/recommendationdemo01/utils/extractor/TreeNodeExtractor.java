package com.morgan.recommendationdemo01.utils.extractor;

import com.morgan.recommendationdemo01.POJO.node.TreeNode;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.ResultSetExtractor;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TreeNodeExtractor implements ResultSetExtractor<List<TreeNode>> {
    @Override
    public List<TreeNode> extractData(ResultSet rs) throws SQLException, DataAccessException {
        List<TreeNode> tree=new ArrayList<>();
        while (rs.next()){
            tree.add(TreeNode.builder()
                    .id(rs.getLong("n.id"))
                    .name(rs.getString("n.name"))
                    .broadId(rs.getLong("n.broad_id"))
                    .maxCount(rs.getByte("n.max_count"))
                    .maxCourse(rs.getByte("n.max_course"))
                    .description(rs.getString("n.description"))
                    .parentId(rs.getLong("r.ancestor_id")).build());
        }
        return tree;
    }
}
