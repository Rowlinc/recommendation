package com.morgan.recommendationdemo01.component.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 响应协议
 * @note 三位响应码,第一位规定响应类型,2为成功,3为系统异常,4为业务异常,5为其他异常,后两位规定响应的业务
 */
@Getter
@RequiredArgsConstructor
public enum Code {

    SUCCESS(200,"执行成功"),
    BUSINESS_IDENTIFY_VERIFY_SUCCESS(203,"身份校验成功"),
    BUSINESS_SQL_UPDATE_SUCCESS(205,"数据修改成功"),
    BUSINESS_SQL_GET_SUCCESS(204,"数据查询成功"),
    BUSINESS_SQL_INSERT_SUCCESS(210,"数据添加成功"),
    BUSINESS_SQL_DELETE_SUCCESS(211,"数据删除成功"),

    SYSTEM_SQL_UNCONNECTED(301,"数据库连接错误"),
    SYSTEM_SQL_DATABASE_EXCEPTION(302,"数据库结构错误或sql错误"),

    BUSINESS_TOKEN_EXPIRED(401,"token过期"),
    BUSINESS_TOKEN_INCORRECT(402,"token不匹配"),
    BUSINESS_TOKEN_BROKEN(408,"token格式损坏"),
    BUSINESS_IDENTIFY_NOT_VERIFY(403,"身份校验错误"),
    BUSINESS_SQL_NODATA(404,"数据不存在"),
    BUSINESS_SQL_FAIL_TO_UPDATE(405,"数据修改失败"),
    BUSINESS_SQL_FAIL_TO_INSERT(410,"数据添加失败"),
    BUSINESS_SQL_FAIL_TO_DELETE(411,"数据删除失败"),
    BUSINESS_SQL_NO_CONDITIONS_TO_DELETE(412,"不满足删除条件"),
    BUSINESS_SQL_LACK_DATA(406,"缺少必要数据"),
    BUSINESS_SQL_REPEAT_INSERT(407,"重复数据"),
    BUSINESS_NULL_POINTER(409,"空指针异常"),
    BUSINESS_CONFLICT_DATA(413,"该数据存在但内容有冲突"),
    BUSINESS_ERROR_FILENAME(414,"文件名非法"),
    BUSINESS_IS_REVIEWED(415,"成绩已认定"),
    BUSINESS_FILE_MOVED(416,"文件已经移动或删除"),

    EXCEPTION(500,"未知的错误类型");

    private final Integer code;
    private final String message;
}
