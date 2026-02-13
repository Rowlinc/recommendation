package com.morgan.recommendationdemo01.component.exception;

import com.auth0.jwt.exceptions.JWTDecodeException;
import com.auth0.jwt.exceptions.SignatureVerificationException;
import com.auth0.jwt.exceptions.TokenExpiredException;
import com.morgan.recommendationdemo01.POJO.VO.Result;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.*;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.Map;

/**
 * 全局异常处理类
 * 将特定的异常自动抛给自己定义的异常
 * 业务异常关联{@link BusinessException}
 * 系统异常关联{@link SystemException}
 * 未指定的异常都抛给{@link Exception}
 */
@RestControllerAdvice
public class ExceptionAdvice {
    //异常日志输出
    private static final Logger logger= LoggerFactory.getLogger(ExceptionAdvice.class);

    /**
     * token不匹配
     * @param sve 鉴权问题输出message到日志文件即可
     * @return 返回信息给前端用于给用户反馈
     */
    @ExceptionHandler(SignatureVerificationException.class)
    public Result handleSignatureVerificationException(SignatureVerificationException sve){
        // 仅记录，不输出堆栈
        logger.warn("JWT 签名验证失败: {}",sve.getMessage());
        BusinessException businessException=BusinessException.builder()
                .code(Code.BUSINESS_TOKEN_BROKEN).build();
        return handleBusinessException(businessException);
    }
    /**
     * JWT验证格式损坏
     * @param de 把错误完整堆栈信息发送到日志进行维护
     * @return 返回信息给前端用于给用户反馈
     */
    @ExceptionHandler(JWTDecodeException.class)
    public Result handleJWTDecodeException(JWTDecodeException de){
        logger.error("\ntoken不匹配: {}",de.getMessage());
        BusinessException businessException=BusinessException.builder()
                .code(Code.BUSINESS_TOKEN_INCORRECT).build();
        return handleBusinessException(businessException);
    }
    /**
     * token过期
     * 不需要详细信息,因为token过期属于权限问题
     * @return 返回信息给前端用于给用户反馈
     */
    @ExceptionHandler(TokenExpiredException.class)
    public Result handleTokenExpiredException(){
        BusinessException businessException=BusinessException.builder()
                .code(Code.BUSINESS_TOKEN_EXPIRED).build();
        return handleBusinessException(businessException);
    }



    /**
     * 唯一键冲突
     * @param de 数据重复信息输出到日志
     * @return 附加信息给前端
     */
    @ExceptionHandler(DuplicateKeyException.class)
    public Result handleDuplicateKeyException(DuplicateKeyException de){
        //日志输出为warn级别,因为通常是用户操作问题
        logger.warn("数据重复插入 | 冲突信息: {}", de.getMessage());
        BusinessException businessException=BusinessException.builder()
                .code(Code.BUSINESS_SQL_REPEAT_INSERT).build();
        return handleBusinessException(businessException);
    }

    /**
     * 数据不存在
     * @param erda 用户操作问题仅输出信息到日志
     * @return 发送数据不存在消息给前端
     */
    @ExceptionHandler(EmptyResultDataAccessException.class)
    public Result handleEmptyResultDataAccessException(EmptyResultDataAccessException erda){
        logger.warn("数据不存在: {}",erda.getMessage());
        BusinessException businessException=BusinessException.builder()
                .code(Code.BUSINESS_SQL_NODATA).build();
        return handleBusinessException(businessException);
    }

    /**
     * sql错误
     * @param idar 用户操作问题仅输出信息到日志
     * @return 发送数据不存在消息给前端
     */
    @ExceptionHandler(InvalidDataAccessResourceUsageException.class)
    public Result handleInvalidDataAccessResourceUsageException(InvalidDataAccessResourceUsageException idar){
        logger.warn("sql语法错误或数据库表不存在: {}",idar.getMessage());
        SystemException systemException=SystemException.builder()
                .code(Code.SYSTEM_SQL_DATABASE_EXCEPTION).build();
        return handleSystemException(systemException);
    }

    /**
     * 数据完整性错误
     * @param dive 用户操作问题
     * @return 返回缺少信息消息给前端
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public Result handleDataIntegrityViolationException(DataIntegrityViolationException dive){
        logger.warn("数据完整性错误: {}",dive.getMessage());
        BusinessException businessException=BusinessException.builder()
                .code(Code.BUSINESS_SQL_LACK_DATA).build();
        return handleBusinessException(businessException);
    }

    /**
     * 空指针异常
     */
    @ExceptionHandler(NullPointerException.class)
    public Result handleNullPointerException(NullPointerException npe){
        logger.warn("空指针异常: {}",npe.getMessage());
        BusinessException businessException=BusinessException.builder()
                .code(Code.BUSINESS_NULL_POINTER).build();
        return handleBusinessException(businessException);
    }

    /**
     * 数据库所有的错误都会被spring抛给更抽象的{@link DataAccessException} ,这是为了让spring兼容所有的数据库
     * @return 抛给系统异常处理主要是因为属于大部分业务异常的子类在上面处理了,留到这里的基本就是连接问题
     */
    @ExceptionHandler(DataAccessException.class)
    public Result handleDataAccessException(DataAccessException dae){
        logger.error("数据库连接错误: {}",dae.getMessage());
        SystemException systemException=SystemException.builder()
                .code(Code.SYSTEM_SQL_UNCONNECTED).build();
        return handleSystemException(systemException);
    }

    /**
     * 系统异常处理
     * 将系统异常返回给维护人员进行处理
     */
    @ExceptionHandler(SystemException.class)
    public Result handleSystemException(SystemException se){
        return Result.builder()
                .code(se.getCode().getCode())
                .message(se.getCode().getMessage())
                .data(Map.of()).build();
    }

    /**
     * 业务异常处理
     * 按事先规定好的处理流程处理异常
     * 把异常信息返回给维护人员
     */
    @ExceptionHandler(BusinessException.class)
    public Result handleBusinessException(BusinessException be){
        return Result.builder()
                .code(be.getCode().getCode())
                .message(be.getCode().getMessage())
                .data(Map.of()).build();
    }

    /**
     * 其他异常处理
     * 所有未考虑到的业务异常和系统异常由其他异常类处理
     * 在获取到这些异常之后将异常传给后端维护人员处理
     * 把这些异常添加到自定义异常中扩充自己的异常库
     * @param e 异常的具体信息
     */
    @ExceptionHandler(Exception.class)
    public Result handleException(Exception e){
        logger.error("未知的错误类型: {}",e.getMessage());
        return Result.error(Code.EXCEPTION,e);
    }

}
