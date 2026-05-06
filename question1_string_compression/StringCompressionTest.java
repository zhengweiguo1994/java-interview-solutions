package com.interview.compression;

/**
 * 字符串压缩与解压缩自动化测试类
 * 
 * 提供8个自动化测试用例，验证压缩和解压算法的正确性
 */
public class StringCompressionTest {

    // 测试用例计数
    private static int totalTests = 0;
    private static int passedTests = 0;

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║   字符串压缩与解压缩 - 自动化测试                      ║");
        System.out.println("╚════════════════════════════════════════════════════════╝\n");

        // 执行所有测试用例
        testCase("无连续重复字符", "abcbc", "abcbc");
        testCase("多个连续重复", "xxxyyyyyyz", "3x6yz");
        testCase("全部相同字符", "aaaa", "4a");
        testCase("混合场景", "abbbccccaabbbcd", "1a3b4c2a3b1c1d");
        testCase("单个字符", "a", "a");
        testCase("成对重复", "aabbcc", "2a2b2c");
        testCase("长连续重复", "aaaaaaaaaa", "10a");
        testCase("无重复字符", "abcdefg", "abcdefg");

        // 输出测试总结
        printSummary();
    }

    /**
     * 执行单个测试用例
     */
    private static void testCase(String description, String original, String expectedCompressed) {
        totalTests++;
        String actualCompressed = StringCompressionUtil.compress(original);
        String decompressed = StringCompressionUtil.decompress(actualCompressed);
        boolean compressionPass = actualCompressed.equals(expectedCompressed);
        boolean decompressionPass = decompressed.equals(original);
        boolean overallPass = compressionPass && decompressionPass;

        if (overallPass) {
            passedTests++;
        }

        System.out.println("测试 #" + totalTests + ": " + description);
        System.out.println("  原始字符串: " + original);
        System.out.println("  期望压缩: " + expectedCompressed);
        System.out.println("  实际压缩: " + actualCompressed);
        System.out.println("  压缩验证: " + (compressionPass ? "✓ PASS" : "✗ FAIL"));
        System.out.println("  解压字符串: " + decompressed);
        System.out.println("  解压验证: " + (decompressionPass ? "✓ PASS" : "✗ FAIL"));
        System.out.println("  总体结果: " + (overallPass ? "✓ PASS" : "✗ FAIL"));
        System.out.println();
    }

    /**
     * 打印测试总结
     */
    private static void printSummary() {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║                    测试总结                            ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║ 总测试数: " + padRight(String.valueOf(totalTests), 45) + "║");
        System.out.println("║ 通过测试: " + padRight(String.valueOf(passedTests), 45) + "║");
        System.out.println("║ 失败测试: " + padRight(String.valueOf(totalTests - passedTests), 45) + "║");
        System.out.println("║ 成功率: " + padRight(String.format("%.2f%%", (double) passedTests / totalTests * 100), 46) + "║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║ 结果: " + 
            (passedTests == totalTests ? "✓ 全部通过" : "✗ 部分失败") + 
            padRight("", passedTests == totalTests ? 35 : 34) + "║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
    }

    /**
     * 字符串右对齐补全空格
     */
    private static String padRight(String str, int length) {
        return String.format("%-" + length + "s", str);
    }
}
