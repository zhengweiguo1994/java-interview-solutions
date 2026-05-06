package com.interview.compression;

import java.util.Scanner;

/**
 * 字符串压缩与解压缩交互式主程序
 * 
 * 功能：
 * 1. 读取用户键盘输入
 * 2. 进行字符串压缩
 * 3. 进行字符串解压缩
 * 4. 验证压缩-解压缩的一致性
 */
public class StringCompressionMain {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continueLoop = true;

        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║      字符串压缩与解压缩工具            ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        while (continueLoop) {
            System.out.println("请选择操作:");
            System.out.println("1. 压缩字符串");
            System.out.println("2. 解压缩字符串");
            System.out.println("3. 完整测试（压缩->解压->验证）");
            System.out.println("4. 退出程序");
            System.out.print("\n请输入选择 (1-4): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handleCompress(scanner);
                    break;
                case "2":
                    handleDecompress(scanner);
                    break;
                case "3":
                    handleFullTest(scanner);
                    break;
                case "4":
                    continueLoop = false;
                    System.out.println("\n感谢使用，再见！");
                    break;
                default:
                    System.out.println("❌ 无效的选择，请重新输入\n");
            }
        }

        scanner.close();
    }

    /**
     * 处理压缩操作
     */
    private static void handleCompress(Scanner scanner) {
        System.out.print("\n请输入要压缩的字符串: ");
        String original = scanner.nextLine();
        String compressed = StringCompressionUtil.compress(original);

        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("✓ 压缩结果:");
        System.out.println("  原始字符串: " + original);
        System.out.println("  压缩字符串: " + compressed);
        if (original.length() > 0) {
            double compressionRate = (1 - (double) compressed.length() / original.length()) * 100;
            System.out.println("  压缩率: " + String.format("%.2f%%", compressionRate));
        }
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
    }

    /**
     * 处理解压缩操作
     */
    private static void handleDecompress(Scanner scanner) {
        System.out.print("\n请输入要解压缩的字符串: ");
        String compressed = scanner.nextLine();
        String decompressed = StringCompressionUtil.decompress(compressed);

        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("✓ 解压结果:");
        System.out.println("  压缩字符串: " + compressed);
        System.out.println("  解压字符串: " + decompressed);
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
    }

    /**
     * 处理完整测试
     */
    private static void handleFullTest(Scanner scanner) {
        System.out.print("\n请输入测试字符串: ");
        String original = scanner.nextLine();
        String compressed = StringCompressionUtil.compress(original);
        String decompressed = StringCompressionUtil.decompress(compressed);
        boolean isConsistent = original.equals(decompressed);

        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║          完整测试结果                  ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║ 原始字符串: " + padRight(original, 24) + "║");
        System.out.println("║ 压缩字符串: " + padRight(compressed, 24) + "║");
        System.out.println("║ 解压字符串: " + padRight(decompressed, 24) + "║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║ 一致性验证: " + (isConsistent ? "✓ PASS" : "✗ FAIL") + 
            padRight("", isConsistent ? 20 : 21) + "║");
        System.out.println("╚════════════════════════════════════════╝\n");
    }

    /**
     * 字符串右对齐补全空格
     */
    private static String padRight(String str, int length) {
        return String.format("%-" + length + "s", str);
    }
}
