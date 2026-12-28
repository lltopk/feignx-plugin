package com.lyflexi.feignx.utils;

/**
 * 字符串工具类(自封装,不依赖 commons-lang3)
 *
 * @Author: feignx
 */
public final class StringUtil {

    private StringUtil() {
    }

    /**
     * 字符串为空、仅空白字符或长度为0时返回 true
     */
    public static boolean isBlank(String str) {
        if (str == null) {
            return true;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static boolean isNotBlank(String str) {
        return !isBlank(str);
    }

    /**
     * 规范化 URL 路径：合并连续 '/'、确保非空路径以 '/' 开头、去除长度大于 1 时的末尾 '/'
     */
    public static String normalizePath(String path) {
        if (isBlank(path)) {
            return "";
        }
        StringBuilder sb = new StringBuilder(path.length());
        boolean prevSlash = false;
        for (int i = 0; i < path.length(); i++) {
            char c = path.charAt(i);
            if (c == '/') {
                if (!prevSlash) {
                    sb.append(c);
                    prevSlash = true;
                }
            } else {
                sb.append(c);
                prevSlash = false;
            }
        }
        if (sb.length() == 0) {
            return "";
        }
        if (sb.charAt(0) != '/') {
            sb.insert(0, '/');
        }
        if (sb.length() > 1 && sb.charAt(sb.length() - 1) == '/') {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }
}
