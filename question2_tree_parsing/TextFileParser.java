package com.interview.tree;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * 文本文件解析器
 * 
 * 功能：
 * 1. 读取指定格式的文本文件（空格分隔的id、fid、text）
 * 2. 将文件内容解析为TreeNode对象列表
 */
public class TextFileParser {

    /**
     * 从文本文件解析树节点
     * 
     * 文件格式说明：
     * - 每行为一条记录
     * - 以空格分隔: id fid text
     * - 示例: 0 -1 根节点
     * 
     * @param filePath 文件路径
     * @return TreeNode列表
     * @throws IOException 文件读取异常
     */
    public static List<TreeNode> parseFile(String filePath) throws IOException {
        List<TreeNode> nodes = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();

                // 跳过空行
                if (line.isEmpty()) {
                    continue;
                }

                try {
                    TreeNode node = parseLine(line);
                    if (node != null) {
                        nodes.add(node);
                    }
                } catch (Exception e) {
                    System.err.println("警告: 第" + lineNumber + "行解析失败: " + e.getMessage());
                }
            }
        } catch (FileNotFoundException e) {
            throw new FileNotFoundException("文件不存在: " + filePath);
        }

        return nodes;
    }

    /**
     * 解析单行数据
     * 
     * @param line 单行数据
     * @return TreeNode 对象
     */
    private static TreeNode parseLine(String line) {
        // 使用空格分隔
        String[] parts = line.split("\\s+");

        if (parts.length < 3) {
            throw new IllegalArgumentException("格式错误，应为: id fid text");
        }

        try {
            int id = Integer.parseInt(parts[0]);
            int fid = Integer.parseInt(parts[1]);
            
            // text 为第三个及之后的部分（支持空格）
            StringBuilder textBuilder = new StringBuilder();
            for (int i = 2; i < parts.length; i++) {
                if (i > 2) textBuilder.append(" ");
                textBuilder.append(parts[i]);
            }

            return new TreeNode(id, fid, textBuilder.toString());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("ID和FID必须为整数");
        }
    }
}
