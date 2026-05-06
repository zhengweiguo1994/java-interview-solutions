package com.interview.tree;

import java.util.ArrayList;
import java.util.List;

/**
 * 树节点类
 * 
 * 表示树结构中的一个节点，包含id、父id、文本和子节点列表
 */
public class TreeNode {
    private int id;           // 节点ID
    private int fid;          // 父节点ID
    private String text;      // 节点文本
    private List<TreeNode> children;  // 子节点列表

    /**
     * 构造函数
     */
    public TreeNode(int id, int fid, String text) {
        this.id = id;
        this.fid = fid;
        this.text = text;
        this.children = new ArrayList<>();
    }

    // Getter 方法
    public int getId() {
        return id;
    }

    public int getFid() {
        return fid;
    }

    public String getText() {
        return text;
    }

    public List<TreeNode> getChildren() {
        return children;
    }

    /**
     * 添加子节点
     */
    public void addChild(TreeNode child) {
        this.children.add(child);
    }

    /**
     * 转为字符串（用于调试）
     */
    @Override
    public String toString() {
        return "TreeNode{" +
                "id=" + id +
                ", fid=" + fid +
                ", text='" + text + '\'' +
                ", children=" + children.size() +
                '}';
    }
}
