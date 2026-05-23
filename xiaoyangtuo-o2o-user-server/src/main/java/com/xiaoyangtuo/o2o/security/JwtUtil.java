package com.xiaoyangtuo.o2o.security;

import com.xiaoyangtuo.o2o.common.BusinessException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expire}")
    private Long expire;

    private SecretKey key;

    @PostConstruct
    public void init() {
        byte[] bytes = secret.getBytes(StandardCharsets.UTF_8);
        if (bytes.length < 32) {
            String padded = secret + "-padding-for-jwt-key";
            bytes = Decoders.BASE64.decode(java.util.Base64.getEncoder()
                    .encodeToString(padded.getBytes(StandardCharsets.UTF_8)));
        }
        this.key = Keys.hmacShaKeyFor(bytes);
    }

    public String generateToken(AuthUser user) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", user.getUserId());
        claims.put("username", user.getUsername());
        claims.put("phone", user.getPhone());
        claims.put("role", user.getRole());

        Instant now = Instant.now();
        return Jwts.builder()
                .claims(claims)
                .issuedAt(Date.from(now))
                .expiration(Date.from(now.plusSeconds(expire)))
                .signWith(key)
                .compact();
    }

    public Claims parseToken(String token) {
        try {
            return Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        } catch (Exception ex) {
            throw new BusinessException(401, "登录已过期，请重新登录");
        }
    }

    public AuthUser parseAuthUser(String token) {
        Claims claims = parseToken(token);
        return AuthUser.builder()
                .userId(claims.get("userId", Long.class))
                .username(claims.get("username", String.class))
                .phone(claims.get("phone", String.class))
                .role(claims.get("role", String.class))
                .build();
    }
}
