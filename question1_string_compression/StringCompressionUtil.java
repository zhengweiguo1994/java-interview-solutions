package com.interview.compression;

/**
 * 字符串压缩与解压缩工具类
 * 
 * 压缩规则：
 * 1. 仅压缩连续重复出现的字符
 * 2. 压缩格式为：重复次数+字符（重复次数>1时才压缩）
 * 
 * 示例：
 * - "abcbc" -> "abcbc" (无连续重复)
 * - "xxxyyyyyyz" -> "3x6yz" (x重复3次，y重复6次，z不压缩)
 */
public class StringCompressionUtil {

    /**
     * 压缩字符串
     * 时间复杂度：O(n)
     * 空间复杂度：O(n)
     * 
     * @param original 原始字符串
     * @return 压缩后的字符串
     */
    public static String compress(String original) {
        // 参数校验
        if (original == null || original.length() == 0) {
            return original;
        }

        StringBuilder compressed = new StringBuilder();
        int count = 1;

        for (int i = 0; i < original.length(); i++) {
            char currentChar = original.charAt(i);

            // 判断下一个字符是否相同
            if (i + 1 < original.length() && original.charAt(i + 1) == currentChar) {
                count++;
            } else {
                // 当前字符序列结束，添加到结果
                if (count > 1) {
                    compressed.append(count).append(currentChar);
                } else {
                    compressed.append(currentChar);
                }
                count = 1;
            }
        }

        return compressed.toString();
    }

    /**
     * 解压缩字符串
     * 时间复杂度：O(n)
     * 空间复杂度：O(n)
     * 
     * @param compressed 压缩后的字符串
     * @return 解压后的字符串
     */
    public static String decompress(String compressed) {
        // 参数校验
        if (compressed == null || compressed.length() == 0) {
            return compressed;
        }

        StringBuilder decompressed = new StringBuilder();
        int i = 0;

        while (i < compressed.length()) {
            char currentChar = compressed.charAt(i);

            // 检查当前字符是否为数字
            if (Character.isDigit(currentChar)) {
                // 提取完整的数字（支持多位数字）
                StringBuilder numBuilder = new StringBuilder();
                while (i < compressed.length() && Character.isDigit(compressed.charAt(i))) {
                    numBuilder.append(compressed.charAt(i));
                    i++;
                }

                int count = Integer.parseInt(numBuilder.toString());

                // 下一个字符应该是要重复的字符
                if (i < compressed.length()) {
                    char repeatChar = compressed.charAt(i);
                    for (int j = 0; j < count; j++) {
                        decompressed.append(repeatChar);
                    }
                    i++;
                }
            } else {
                // 直接添加非数字字符
                decompressed.append(currentChar);
                i++;
            }
        }

        return decompressed.toString();
    }

    /**
     * 验证压缩-解压过程的一致性
     * 
     * @param original 原始字符串
     * @return true 表示压缩-解压后与原始字符串一致，false 表示不一致
     */
    public static boolean validateConsistency(String original) {
        if (original == null) {
            return false;
        }
        String compressed = compress(original);
        String decompressed = decompress(compressed);
        return original.equals(decompressed);
    }
}
