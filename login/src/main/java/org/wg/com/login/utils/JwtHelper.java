package org.wg.com.login.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.CompressionCodecs;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.util.StringUtils;

import java.util.Date;

public class JwtHelper {
    private static final long tokenExpiration = 24 * 60 * 60 * 1000; // 24 hours
    private static final String tokenSignKey = "zhkt123456"; // Secret Key

    public static String createToken(Long userId, String userName, Integer userType) {
        String token = Jwts.builder()
                .setSubject("ZH-KT-USER")
                .setExpiration(new Date(System.currentTimeMillis() + tokenExpiration))
                .claim("userId", userId)
                .claim("userName", userName)
                .claim("userType", userType)
                .signWith(SignatureAlgorithm.HS512, tokenSignKey)
                .compressWith(CompressionCodecs.GZIP)
                .compact();
        return token;
    }

    public static Long getUserId(String token) {
        if (!StringUtils.hasText(token))
            return null;
        try {
            Claims claims = Jwts.parser().setSigningKey(tokenSignKey).parseClaimsJws(token).getBody();
            Integer userId = (Integer) claims.get("userId");
            return userId.longValue();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Integer getUserType(String token) {
        if (!StringUtils.hasText(token))
            return null;
        try {
            Claims claims = Jwts.parser().setSigningKey(tokenSignKey).parseClaimsJws(token).getBody();
            return (Integer) claims.get("userType");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String getUserName(String token) {
        if (!StringUtils.hasText(token))
            return "";
        try {
            Claims claims = Jwts.parser().setSigningKey(tokenSignKey).parseClaimsJws(token).getBody();
            return (String) claims.get("userName");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
