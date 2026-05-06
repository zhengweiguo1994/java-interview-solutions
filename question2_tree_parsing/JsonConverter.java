package com.interview.tree;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * JSON转换工具类
 * 
 * 功能：
 * 1. 将TreeNode对象转换为Map结构
 * 2. 生成JSON格式字符串（手工实现，不依赖外部库）
 */
public class JsonConverter {

    /**
     * 将树节点转换为Map结构（便于JSON序列化）
     * 
     * @param root 树的根节点
     * @return Map 结构
     */
    public static Map<String, Object> toMap(TreeNode root) {
        if (root == null) {
            return null;
        }

        Map<String, Object> map = new LinkedHashMap<>();
        map.put("id", root.getId());
        map.put("fid", root.getFid());
        map.put("text", root.getText());

        // 如果有子节点，添加children数组
        if (!root.getChildren().isEmpty()) {
            List<Map<String, Object>> childrenList = new java.util.ArrayList<>();
            for (TreeNode child : root.getChildren()) {
                childrenList.add(toMap(child));
            }
            map.put("children", childrenList);
        }

        return map;
    }

    /**
     * 将Map结构转换为JSON字符串（手工实现）
     * 
     * @param map Map对象
     * @return JSON字符串
     */
    public static String toJsonString(Map<String, Object> map) {
        return toJsonString(map, 0);
    }

    /**
     * 递归将Map结构转换为JSON字符串
     * 
     * @param obj 对象
     * @param indent 缩进级别
     * @return JSON字符串
     */
    private static String toJsonString(Object obj, int indent) {
        if (obj == null) {
            return "null";
        }

        if (obj instanceof String) {
            return '"' + ((String) obj).replace("\\", "\\\\").replace("\"", "\\\"") + '"';
        }

        if (obj instanceof Number) {
            return obj.toString();
        }

        if (obj instanceof Boolean) {
            return obj.toString();
        }

        if (obj instanceof Map) {
            return mapToJsonString((Map<String, Object>) obj, indent);
        }

        if (obj instanceof List) {
            return listToJsonString((List<?>) obj, indent);
        }

        return '"' + obj.toString() + '"';
    }

    /**
     * Map转JSON字符串
     */
    private static String mapToJsonString(Map<String, Object> map, int indent) {
        if (map.isEmpty()) {
            return "{}";
        }

        StringBuilder sb = new StringBuilder();
        String newLine = "\n";
        String currentIndent = getIndent(indent);
        String nextIndent = getIndent(indent + 1);

        sb.append("{\n");

        int count = 0;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            sb.append(nextIndent)
                    .append('"').append(entry.getKey()).append("\": ")
                    .append(toJsonString(entry.getValue(), indent + 1));

            if (++count < map.size()) {
                sb.append(",");
            }
            sb.append(newLine);
        }

        sb.append(currentIndent).append("}");
        return sb.toString();
    }

    /**
     * List转JSON字符串
     */
    private static String listToJsonString(List<?> list, int indent) {
        if (list.isEmpty()) {
            return "[]";
        }

        StringBuilder sb = new StringBuilder();
        String newLine = "\n";
        String currentIndent = getIndent(indent);
        String nextIndent = getIndent(indent + 1);

        sb.append("[\n");

        for (int i = 0; i < list.size(); i++) {
            sb.append(nextIndent)
                    .append(toJsonString(list.get(i), indent + 1));

            if (i < list.size() - 1) {
                sb.append(",");
            }
            sb.append(newLine);
        }

        sb.append(currentIndent).append("]");
        return sb.toString();
    }

    /**
     * 获取缩进字符串
     */
    private static String getIndent(int level) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < level; i++) {
            sb.append("  ");
        }
        return sb.toString();
    }
}
