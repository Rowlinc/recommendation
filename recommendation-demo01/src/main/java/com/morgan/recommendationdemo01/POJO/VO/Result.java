package com.morgan.recommendationdemo01.POJO.VO;

import com.morgan.recommendationdemo01.component.exception.Code;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Map;

/**
 * 后端给前端传递的信息封装对象
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Result {
    public Integer code;
    public String message;
    public Object data;

    /**
     * @note 用于无需反馈的操作
     * @return 返回一个Result,仅包含基本的成功通知
     */
    public static Result success(){
        return Result.builder()
                .code(Code.SUCCESS.getCode())
                .message(Code.SUCCESS.getMessage())
                .data(Map.of()).build();
    }

    public static Result success(Code code){
        return Result.builder()
                .code(code.getCode())
                .message(code.getMessage())
                .data(Map.of()).build();
    }

    /**
     * @note 用于需要反馈的操作
     * @return 返回一个包含操作反馈的Result
     */
    public static Result success(Code code,Object data){
        return Result.builder()
                .code(code.getCode())
                .message(code.getMessage())
                .data(data).build();
    }

    /**
     * @note 用于基本的错误反馈
     * @return 返回一个Result,包含基本的错误通知
     */
    public static Result error(){
        return Result.builder()
                .code(Code.EXCEPTION.getCode())
                .message(Code.EXCEPTION.getMessage())
                .data(Map.of()).build();
    }
    /**
     * @note 用于需要特殊说明的错误
     * @
     */
    public static Result error(Code code){
        return Result.builder()
                .code(code.getCode())
                .message(code.getMessage())
                .data(Map.of()).build();
    }
    public static Result error(Code code,Object data){
        return Result.builder()
                .code(code.getCode())
                .message(code.getMessage())
                .data(data).build();
    }
    public static Result error(Object data){
        return Result.builder()
                .data(data).build();
    }
}
