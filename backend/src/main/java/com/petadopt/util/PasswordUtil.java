package com.petadopt.util;

import org.mindrot.jbcrypt.BCrypt;

/**
 * 密码加密工具类 - 使用BCrypt加密
 */
public class PasswordUtil {
    
    /**
     * 对密码进行BCrypt加密
     * @param rawPassword 原始密码
     * @return BCrypt加密后的密码
     */
    public static String encode(String rawPassword) {
        return BCrypt.hashpw(rawPassword, BCrypt.gensalt(12));
    }
    
    /**
     * 验证密码是否匹配
     * @param rawPassword 原始密码
     * @param hashedPassword 数据库中存储的BCrypt加密密码
     * @return 是否匹配
     */
    public static boolean matches(String rawPassword, String hashedPassword) {
        try {
            return BCrypt.checkpw(rawPassword, hashedPassword);
        } catch (Exception e) {
            return false;
        }
    }
}
