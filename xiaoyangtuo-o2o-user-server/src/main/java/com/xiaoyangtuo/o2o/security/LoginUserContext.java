package com.xiaoyangtuo.o2o.security;

public final class LoginUserContext {

    private static final ThreadLocal<AuthUser> HOLDER = new ThreadLocal<>();

    private LoginUserContext() {
    }

    public static void set(AuthUser user) {
        HOLDER.set(user);
    }

    public static AuthUser get() {
        return HOLDER.get();
    }

    public static Long getUserId() {
        AuthUser user = HOLDER.get();
        return user == null ? null : user.getUserId();
    }

    public static void clear() {
        HOLDER.remove();
    }
}
