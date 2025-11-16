package com.six.xin_sheng.util;
//
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//import javax.crypto.SecretKey;
//import java.nio.charset.StandardCharsets;
//import java.util.Date;
//
//@Component
//public class JwtUtil {
//
//    @Value("${spring.jwt.secret}")
//    private String secret; // JWT密钥（从配置文件读取）
//    @Value("${spring.jwt.expire}")
//    private Long expire; // 有效期（毫秒）
//
//    // 生成令牌（携带用户ID）
//    public String generateToken(Long userId) {
//        SecretKey key = Keys.hmacShaKeyFor(secret.getBytes());
//        return Jwts.builder()
//                .claim("userId", userId) // 自定义载荷：用户ID
//                .setExpiration(new Date(System.currentTimeMillis() + expire)) // 过期时间
//                .signWith(key) // 签名
//                .compact();
//    }
//
//    // 验证令牌并获取用户ID
//    public Long getUserIdFromToken(String token) {
////        SecretKey key = Keys.hmacShaKeyFor(secret.getBytes());
//        // 生成密钥时显式指定UTF-8编码（与配置文件编码统一）
//        SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
//        Claims claims = Jwts.parserBuilder()
//                .setSigningKey(key)
//                .build()
//                .parseClaimsJws(token)
//                .getBody();
//        return claims.get("userId", Long.class);
//    }
//}


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtil {

    @Value("${spring.jwt.secret}")
    private String secret; // JWT密钥（从配置文件读取，建议含大小写+数字+特殊字符）

    @Value("${spring.jwt.expire}")
    private Long expire; // 有效期（毫秒，如86400000=24小时）

    // 生成令牌（携带用户ID，用于登录成功返回）
    public String generateToken(Long userId) {
        SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        return Jwts.builder()
                .claim("userId", userId) // 自定义载荷：用户唯一标识
                .setExpiration(new Date(System.currentTimeMillis() + expire)) // 过期时间
                .signWith(key) // HMAC-SHA签名，确保Token不被篡改
                .compact();
    }

    // 验证令牌并获取用户ID（用于接口认证时提取用户身份）
    public Long getUserIdFromToken(String token) {
        try {
            SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();

            // 主动校验Token过期时间
            if (claims.getExpiration().before(new Date())) {
                throw new RuntimeException("Token已过期，请重新登录");
            }

            return claims.get("userId", Long.class);
        } catch (ExpiredJwtException e) {
            throw new RuntimeException("Token已过期，请重新登录");
        } catch (Exception e) {
            // 覆盖签名错误、Token格式错误等所有异常，返回统一提示
            throw new RuntimeException("Token解析失败，无效的登录状态");
        }
    }
}