package org.wg.com.service.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.util.StringUtils;

public class JwtHelper {
    private static final String tokenSignKey = "zhkt123456"; // Secret Key

    public static Long getUserId(String token) {
        if (!StringUtils.hasText(token))
            return null;
        try {
            Claims claims = Jwts.parser().setSigningKey(tokenSignKey).parseClaimsJws(token).getBody();
            Object userId = claims.get("userId");
            if (userId instanceof Integer) {
                return ((Integer) userId).longValue();
            }
            if (userId instanceof Long) {
                return (Long) userId;
            }
            return Long.valueOf(userId.toString());
        } catch (Exception e) {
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
            return null;
        }
    }
}
