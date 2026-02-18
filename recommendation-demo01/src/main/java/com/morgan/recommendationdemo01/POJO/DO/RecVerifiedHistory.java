package com.morgan.recommendationdemo01.POJO.DO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.ReadOnlyProperty;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecVerifiedHistory {
    @Id
    @CreatedBy
    private Long id;
    private Long studentId;
    private Long userId;
    private String comment;
    private BigDecimal score;
    @ReadOnlyProperty
    private LocalDateTime createTime;
}
