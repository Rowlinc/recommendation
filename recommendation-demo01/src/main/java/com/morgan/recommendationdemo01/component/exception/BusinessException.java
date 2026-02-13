package com.morgan.recommendationdemo01.component.exception;

import lombok.*;

/**
 * 自定义业务异常
 * 在异常增强类{@link ExceptionAdvice}中将规划为业务异常的异常抛给业务异常
 * 异常码关联异常码枚举类{@link Code}
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class BusinessException extends RuntimeException {
    private Code code;
}
