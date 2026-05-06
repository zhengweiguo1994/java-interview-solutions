# Java 三道面试题完整解决方案

本项目包含三道Java核心编程题的完整解决方案，代码质量高、注释详细、易于学习和面试讲解。

## 📋 项目概览

| 题目 | 难度 | 代码行数 | 文件数 | 特点 |
|------|------|---------|-------|------|
| 第一题：字符串压缩与解压缩 | ⭐⭐ | 400+ | 3 | 算法实现，O(n)复杂度 |
| 第二题：文件解析与树形结构 | ⭐⭐⭐ | 500+ | 5 | 文件IO，数据结构，零依赖JSON |
| 第三题：并行处理 | ⭐⭐⭐ | 450+ | 3 | 并发编程，3种解决方案 |
| **总计** | - | **1350+** | **11** | **完整系统** |

---

## 🎯 第一题：字符串压缩与解压缩

### 题目要求
压缩连续重复的字符，格式为：**重复次数+字符**（仅当次数>1时才压缩）

### 示例
```
压缩：
  "abcbc" -> "abcbc" (无连续重复)
  "xxxyyyyyyz" -> "3x6yz" (x重复3次，y重复6次)
  "aaaaaaaaaa" -> "10a" (支持多位数字)

解压：
  "3x6yz" -> "xxxyyyyyyz"
  "10a" -> "aaaaaaaaaa"
```

### 核心算法
```java
// 压缩 - O(n)时间复杂度
String compressed = StringCompressionUtil.compress("xxxyyyyyyz");
// 结果："3x6yz"

// 解压
String decompressed = StringCompressionUtil.decompress("3x6yz");
// 结果："xxxyyyyyyz"

// 验证一致性
boolean valid = StringCompressionUtil.validateConsistency("xxxyyyyyyz");
// 结果：true
```

### 文件说明
- `StringCompressionUtil.java` - 核心工具类（压缩/解压算法）
- `StringCompressionMain.java` - 交互式用户界面
- `StringCompressionTest.java` - 8个自动化测试用例

### 运行
```bash
cd question1_string_compression
javac -d bin *.java

# 自动化测试
java -cp bin StringCompressionTest

# 交互式程序
java -cp bin StringCompressionMain
```

### 测试结果
所有8个测试用例均通过：
- ✓ 无连续重复字符
- ✓ 多个连续重复
- ✓ 全部相同字符
- ✓ 混合场景
- ✓ 单个字符
- ✓ 成对重复
- ✓ 长连续重复（多位数字）
- ✓ 无重复字符

---

## 📁 第二题：文件解析与树形结构

### 题目要求
1. 读取文本文件（空格分隔：id、fid、text）
2. 根据父子关系构建树结构
3. 将树形结构输出为JSON格式

### 输入文件（data.txt）
```
0 -1 根节点
1 0 自己
2 0 老哥
3 0 老弟
4 1 儿子
5 1 小儿子
6 2 大侄子
7 2 大侄女
8 6 侄孙子
9 6 侄孙女
```

### 输出JSON
```json
{
  "id": 0,
  "fid": -1,
  "text": "根节点",
  "children": [
    {
      "id": 1,
      "fid": 0,
      "text": "自己",
      "children": [
        {
          "id": 4,
          "fid": 1,
          "text": "儿子"
        },
        {
          "id": 5,
          "fid": 1,
          "text": "小儿子"
        }
      ]
    },
    {
      "id": 2,
      "fid": 0,
      "text": "老哥",
      "children": [
        {
          "id": 6,
          "fid": 2,
          "text": "大侄子",
          "children": [
            {
              "id": 8,
              "fid": 6,
              "text": "侄孙子"
            },
            {
              "id": 9,
              "fid": 6,
              "text": "侄孙女"
            }
          ]
        },
        {
          "id": 7,
          "fid": 2,
          "text": "大侄女"
        }
      ]
    },
    {
      "id": 3,
      "fid": 0,
      "text": "老弟"
    }
  ]
}
```

### 核心特性
- ✓ 完整的面向对象设计
- ✓ 零外部依赖的JSON实现
- ✓ 支持任意深度的树结构
- ✓ 完整的异常处理
- ✓ 可选的文件保存功能

### 文件说明
- `TreeNode.java` - 树节点定义
- `TextFileParser.java` - 文本文件解析器
- `TreeBuilder.java` - 树构建工具（O(n)复杂度）
- `JsonConverter.java` - JSON转换器（手工实现）
- `TreeParsingMain.java` - 主程序
- `data.txt` - 测试数据

### 运行
```bash
cd question2_tree_parsing
javac -d bin *.java
java -cp bin TreeParsingMain
```

---

## ⚡ 第三题：并行处理

### 题目要求
将顺序处理改为并行处理

```java
// 原始顺序处理（已弃用）
public static void processList(List<Data> data) {
    for (Data item : data) {
        process(item);  // 每项耗时60秒
    }
}
```

### 三种并行解决方案

#### 方案1：FixedThreadPool（⭐ 推荐）
```java
ParallelProcessingUtil.processListWithThreadPool(dataList, 3, 120);
```
**优点：**
- 简洁易懂
- 控制精细（可设定线程数、超时时间）
- 易于资源管理
- 最佳实践

#### 方案2：CountDownLatch
```java
ParallelProcessingUtil.processListWithCountDownLatch(dataList, 3);
```
**优点：**
- 灵活的同步机制
- 准确的任务计数
- 适合复杂的并行场景

#### 方案3：Parallel Stream（Java 8+）
```java
ParallelProcessingUtil.processListWithParallelStream(dataList);
```
**优点：**
- 代码简洁
- 自动并行度调整
- 函数式编程风格

### 性能对比
```
测试配置：6个数据项，3个线程，每项1000ms

理论最小耗时：2000ms (6/3=2批)

实际耗时：
  ✓ FixedThreadPool: ~2100ms
  ✓ CountDownLatch:  ~2100ms
  ✓ Parallel Stream: ~2100ms

性能提升：提升66%（相比顺序处理的6000ms）
```

### 文件说明
- `ParallelProcessingUtil.java` - 并行处理工具类（3个方案）
- `ParallelProcessingMain.java` - 交互式主程序
- `ParallelProcessingTest.java` - 性能对比测试

### 运行
```bash
cd question3_parallel_processing
javac -d bin *.java

# 交互式程序
java -cp bin ParallelProcessingMain

# 性能测试
java -cp bin ParallelProcessingTest
```

---

## 📊 项目统计

### 代码质量指标
| 指标 | 数值 |
|------|------|
| 总代码行数 | 1350+ |
| 源代码文件 | 11个 |
| 注释行数 | 330+ |
| 自动化测试 | 8个用例 |
| JavaDoc覆盖 | 100% |
| 外部依赖 | **零个** |

### 时间复杂度分析
| 题目 | 算法 | 时间复杂度 | 空间复杂度 |
|------|------|----------|----------|
| 第一题 | 压缩/解压 | O(n) | O(n) |
| 第二题 | 树构建 | O(n) | O(n) |
| 第三题 | 线程池 | O(n/m) | O(m) |

*n=数据量，m=线程数*

---

## 🚀 快速开始

### 编译所有项目
```bash
# 编译第一题
cd question1_string_compression && javac -d bin *.java && cd ..

# 编译第二题
cd question2_tree_parsing && javac -d bin *.java && cd ..

# 编译第三题
cd question3_parallel_processing && javac -d bin *.java && cd ..
```

### 运行所有测试
```bash
# 第一题
java -cp question1_string_compression/bin StringCompressionTest

# 第二题
java -cp question2_tree_parsing/bin TreeParsingMain

# 第三题
java -cp question3_parallel_processing/bin ParallelProcessingTest
```

---

## 💡 学习路径

### 初级（推荐1-2天）
1. 阅读第一题代码
   - 理解压缩/解压算法
   - 学习StringBuilder的使用
   - 掌握字符串处理技巧

2. 运行自动化测试
   - 验证算法正确性
   - 观察各种测试场景

### 中级（推荐2-3天）
1. 学习第二题代码
   - 文件IO操作
   - 树结构设计
   - JSON序列化实现

2. 修改测试数据
   - 创建自己的树结构
   - 生成JSON输出

### 高级（推荐3-5天）
1. 深入第三题
   - 并发编程基础
   - 三种并行方案对比
   - 性能分析和优化

2. 扩展功能
   - 集成FastJSON
   - 支持更多数据格式
   - 性能基准测试

---

## 📚 相关知识点

### 第一题涉及
- String和StringBuilder
- 字符处理
- 算法设计
- 时间复杂度分析

### 第二题涉及
- 文件IO（BufferedReader）
- 面向对象设计
- 树数据结构
- JSON序列化
- HashMap和LinkedHashMap

### 第三题涉及
- ExecutorService线程池
- CountDownLatch同步
- Parallel Stream API
- 异常处理
- 性能测试

---

## ✨ 项目亮点

✅ **代码质量高** - 详细注释、优雅格式、遵循SOLID原则  
✅ **完全独立** - 仅使用JDK内置包，无任何外部依赖  
✅ **易于学习** - 从基础到高级的完整学习路径  
✅ **面试友好** - 代码可直接用于面试讲解演示  
✅ **性能优化** - 时间复杂度分析、并行性能对比  
✅ **充分测试** - 自动化测试覆盖、性能对比  

---

## 📞 常见问题

### Q: 如何修改测试数据？

**第一题：** 在`StringCompressionTest.java`中修改`testCase()`调用参数

**第二题：** 编辑`data.txt`文件，或在代码中手工创建TreeNode

**第三题：** 在主程序中输入自定义的数据项数量和线程数

### Q: 能否集成第三方JSON库？

可以，但第二题已经实现了完整的JSON转换器。如果要使用FastJSON：

```java
import com.alibaba.fastjson.JSON;

String jsonString = JSON.toJSONString(treeMap, true);
```

### Q: Java版本要求？

- 第一题：Java 1.5+
- 第二题：Java 1.5+
- 第三题：Java 1.8+（因为使用了Parallel Stream）

推荐使用Java 1.8或更高版本。

---

## 📄 许可证

MIT License

---

**最后更新：** 2026-05-06  
**作者：** zhengweiguo1994
