package com.interview.tree;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * 文件解析与树形结构构建主程序
 * 
 * 功能流程：
 * 1. 读取文本文件
 * 2. 解析文件内容为树节点
 * 3. 构建树形结构
 * 4. 输出为JSON格式
 */
public class TreeParsingMain {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║      文件解析与树形结构转换工具        ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        // 获取文件路径
        System.out.print("请输入数据文件路径 (或按Enter使用默认: data.txt): ");
        String filePath = scanner.nextLine().trim();
        if (filePath.isEmpty()) {
            filePath = "data.txt";
        }

        try {
            // 第一步：解析文件
            System.out.println("\n[1/3] 正在解析文件...");
            List<TreeNode> nodes = TextFileParser.parseFile(filePath);
            System.out.println("✓ 成功解析 " + nodes.size() + " 条记录\n");

            // 第二步：构建树
            System.out.println("[2/3] 正在构建树结构...");
            TreeNode root = TreeBuilder.buildTree(nodes);
            System.out.println("✓ 树结构构建完成\n");

            if (root == null) {
                System.out.println("❌ 无法构建树（未找到根节点）");
                scanner.close();
                return;
            }

            // 第三步：转换为JSON
            System.out.println("[3/3] 正在转换为JSON格式...");
            Map<String, Object> treeMap = JsonConverter.toMap(root);
            String jsonString = JsonConverter.toJsonString(treeMap);
            System.out.println("✓ JSON转换完成\n");

            // 输出结果
            System.out.println("═══════════════════════════════════════════════════════════");
            System.out.println("JSON 输出结果:");
            System.out.println("═══════════════════════════════════════════════════════════\n");
            System.out.println(jsonString);
            System.out.println("\n═══════════════════════════════════════════════════════════");

            // 提供保存选项
            System.out.print("\n是否保存到文件？(y/n): ");
            String saveChoice = scanner.nextLine().trim().toLowerCase();
            if (saveChoice.equals("y")) {
                String outputPath = "output.json";
                try (java.io.FileWriter writer = new java.io.FileWriter(outputPath)) {
                    writer.write(jsonString);
                    System.out.println("✓ 已保存到: " + outputPath);
                } catch (IOException e) {
                    System.out.println("❌ 保存失败: " + e.getMessage());
                }
            }

        } catch (IOException e) {
            System.out.println("❌ 文件读取失败: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
