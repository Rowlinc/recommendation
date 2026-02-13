package com.morgan.recommendationdemo01.POJO.DO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.ReadOnlyProperty;
import java.time.LocalDateTime;

/**
 * 用户与大类关联表
 * 关联用户id{@link RecUser}和所在大类id{@link RecBroad}
 * @note 只有学生和导员有,管理员没有
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RecUserToBroad {
    @Id
    @CreatedBy
    private Long id;
    /**
     * 本条记录关联的用户id{@link RecUser#id}
     */
    private Long userId;
    /**
     * 本条记录关联的大类id{@link RecBroad#id}
     */
    private Long broadId;

    @ReadOnlyProperty
    private LocalDateTime createTime;
    @ReadOnlyProperty
    private LocalDateTime updateTime;
}
