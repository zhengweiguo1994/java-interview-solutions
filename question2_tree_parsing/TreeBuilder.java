package com.interview.tree;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 树构建工具类
 * 
 * 功能：
 * 1. 从节点列表构建树结构
 * 2. 通过父子关系映射组织树的层级
 */
public class TreeBuilder {

    /**
     * 根据节点列表构建树结构
     * 时间复杂度：O(n)
     * 空间复杂度：O(n)
     * 
     * @param nodes 节点列表
     * @return 树的根节点
     */
    public static TreeNode buildTree(List<TreeNode> nodes) {
        if (nodes == null || nodes.isEmpty()) {
            return null;
        }

        // 创建节点映射（ID -> Node）
        Map<Integer, TreeNode> nodeMap = new HashMap<>();
        TreeNode root = null;

        // 第一步：将所有节点放入映射
        for (TreeNode node : nodes) {
            nodeMap.put(node.getId(), node);
            // 根节点的fid为-1
            if (node.getFid() == -1) {
                root = node;
            }
        }

        // 第二步：构建父子关系
        for (TreeNode node : nodes) {
            // 如果不是根节点
            if (node.getFid() != -1) {
                TreeNode parent = nodeMap.get(node.getFid());
                if (parent != null) {
                    parent.addChild(node);
                }
            }
        }

        return root;
    }
}
