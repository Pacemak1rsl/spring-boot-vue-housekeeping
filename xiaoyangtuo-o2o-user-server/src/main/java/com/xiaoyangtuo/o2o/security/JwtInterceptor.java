package com.xiaoyangtuo.o2o.security;

import com.xiaoyangtuo.o2o.common.BusinessException;
import com.xiaoyangtuo.o2o.common.Constants;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.List;

@Component
public class JwtInterceptor implements HandlerInterceptor {

    private static final List<String> PUBLIC_PATTERNS = List.of(
            "/swagger-ui.html",
            "/swagger-ui/**",
            "/v3/api-docs/**",
            "/api/common/sms/send",
            "/api/common/map/**",
            "/api/common/upload/**",
            "/api/admin/auth/login",
            "/api/merchant/apply",
            "/api/merchant/apply/status",
            "/api/merchant/auth/login",
            "/api/user/auth/register",
            "/api/user/auth/login",
            "/api/user/categories",
            "/api/user/services",
            "/api/user/services/*",
            "/api/user/services/*/reviews",
            "/api/user/shops/*",
            "/api/user/shops/*/services",
            "/api/user/shops/*/reviews",
            "/api/user/recommend/services",
            "/api/user/home"
    );

    private final JwtUtil jwtUtil;
    private final AntPathMatcher matcher = new AntPathMatcher();

    public JwtInterceptor(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        if (HttpMethod.OPTIONS.matches(request.getMethod())) {
            return true;
        }

        String path = request.getRequestURI();
        if (isPublic(path)) {
            return true;
        }

        String authorization = request.getHeader("Authorization");
        if (authorization == null || !authorization.startsWith("Bearer ")) {
            throw new BusinessException(401, "请先登录");
        }

        AuthUser authUser = jwtUtil.parseAuthUser(authorization.substring(7));
        if (path.startsWith("/api/user/") && !Constants.ROLE_USER.equalsIgnoreCase(authUser.getRole())) {
            throw new BusinessException(403, "无权访问当前用户接口");
        }
        if (path.startsWith("/api/merchant/") && !Constants.ROLE_MERCHANT.equalsIgnoreCase(authUser.getRole())) {
            throw new BusinessException(403, "无权访问当前商家接口");
        }
        if (path.startsWith("/api/admin/") && !Constants.ROLE_ADMIN.equalsIgnoreCase(authUser.getRole())) {
            throw new BusinessException(403, "无权访问当前管理员接口");
        }

        LoginUserContext.set(authUser);
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        LoginUserContext.clear();
    }

    private boolean isPublic(String path) {
        if (path.startsWith("/uploads/")) {
            return true;
        }
        if (!path.startsWith("/api/")) {
            return true;
        }
        return PUBLIC_PATTERNS.stream().anyMatch(pattern -> matcher.match(pattern, path));
    }
}
