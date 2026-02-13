package com.morgan.recommendationdemo01.utils;

/**
 * 用来把用户id存入线程和从线程中取出的工具类
 * 用来进行防止水平越权
 */
public class UserIdHolder {
    private static final ThreadLocal<Long> USER_ID_HOLDER=new ThreadLocal<>();

    public static void clear(){
        USER_ID_HOLDER.remove();
    }

    public static void setUserId(Long userId) {
        if (USER_ID_HOLDER.get() != null) {
            clear();
        }
        USER_ID_HOLDER.set(userId);
    }

    public static Long getUserId(){
        return USER_ID_HOLDER.get();
    }

}
