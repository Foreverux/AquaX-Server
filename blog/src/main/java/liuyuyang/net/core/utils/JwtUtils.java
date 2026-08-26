package liuyuyang.net.core.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import liuyuyang.net.core.properties.JwtProperties;
import lombok.Getter;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Date;
import java.util.Map;

public class JwtUtils {
    @Getter
    private static JwtProperties jwtProperties;

    public static void setJwtProperties(JwtProperties properties) {
        if (JwtUtils.jwtProperties == null) {
            JwtUtils.jwtProperties = properties;
        }
    }

    /**
     * 生成jwt
     * 使用Hs256算法, 私匙使用固定秘钥
     *
     * @param claims 设置的信息
     * @return
     */
    public static String createJWT(Map<String, Object> claims) {
        return createJWT(getJwtProperties().getSecretKey(), getJwtProperties().getTtl(), claims);
    }

    /**
     * 生成jwt
     * 使用Hs256算法, 私匙使用固定秘钥
     *
     * @param secretKey jwt秘钥
     * @param ttlMillis jwt过期时间(毫秒)
     * @param claims    设置的信息
     */
    public static String createJWT(String secretKey, long ttlMillis, Map<String, Object> claims) {
        Date exp = new Date(System.currentTimeMillis() + ttlMillis);
        return Jwts.builder()
                .claims(claims)
                .expiration(exp)
                .signWith(hmacKey(secretKey))
                .compact();
    }

    /**
     * 获取签名秘钥
     */
    public static byte[] getSigningKey() {
        return sha256(getJwtProperties().getSecretKey().getBytes(StandardCharsets.UTF_8));
    }

    /**
     * Token解密
     *
     * @param token 加密后的token
     */
    public static Claims parseJWT(String token) {
        return Jwts.parser()
                .verifyWith(Keys.hmacShaKeyFor(getSigningKey()))
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    // HS256 要求密钥至少 32 字节，用 SHA-256 把任意长度秘钥派生为 256 位密钥
    private static SecretKey hmacKey(String secretKey) {
        return Keys.hmacShaKeyFor(sha256(secretKey.getBytes(StandardCharsets.UTF_8)));
    }

    private static byte[] sha256(byte[] input) {
        try {
            return MessageDigest.getInstance("SHA-256").digest(input);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 不可用", e);
        }
    }
}
