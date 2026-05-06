# 快速开始指南

## 环境要求

- Java 1.8 或更高版本
- 任何支持javac编译的系统（Windows/Linux/Mac）

## 目录结构

```
java-interview-solutions/
├── question1_string_compression/
│   ├── StringCompressionUtil.java
│   ├── StringCompressionMain.java
│   └── StringCompressionTest.java
├── question2_tree_parsing/
│   ├── TreeNode.java
│   ├── TextFileParser.java
│   ├── TreeBuilder.java
│   ├── JsonConverter.java
│   ├── TreeParsingMain.java
│   └── data.txt
├── question3_parallel_processing/
│   ├── ParallelProcessingUtil.java
│   ├── ParallelProcessingMain.java
│   └── ParallelProcessingTest.java
├── README.md
└── QUICK_START.md
```

## 编译所有项目

### 步骤1：编译第一题
```bash
cd question1_string_compression
javac -d bin StringCompressionUtil.java StringCompressionMain.java StringCompressionTest.java
cd ..
```

### 步骤2：编译第二题
```bash
cd question2_tree_parsing
javac -d bin TreeNode.java TextFileParser.java TreeBuilder.java JsonConverter.java TreeParsingMain.java
cd ..
```

### 步骤3：编译第三题
```bash
cd question3_parallel_processing
javac -d bin ParallelProcessingUtil.java ParallelProcessingMain.java ParallelProcessingTest.java
cd ..
```

## 运行程序

### 第一题：字符串压缩与解压缩

#### 方式1：自动化测试（推荐首先运行）
```bash
cd question1_string_compression
java -cp bin StringCompressionTest
```

**预期输出：**
```
╔════════════════════════════════════════════════════════╗
║   字符串压缩与解压缩 - 自动化测试                      ║
╚════════════════════════════════════════════════════════╝

测试 #1: 无连续重复字符
  原始字符串: abcbc
  期望压缩: abcbc
  实际压缩: abcbc
  压缩验证: ✓ PASS
  解压字符串: abcbc
  解压验证: ✓ PASS
  总体结果: ✓ PASS

... (更多测试)

╔════════════════════════════════════════════════════════╗
║                    测试总结                            ║
╠════════════════════════════════════════════════════════╣
║ 总测试数: 8                                            ║
║ 通过测试: 8                                            ║
║ 失败测试: 0                                            ║
║ 成功率: 100.00%                                        ║
╠════════════════════════════════════════════════════════╣
║ 结果: ✓ 全部通过                                      ║
╚════════════════════════════════════════════════════════╝
```

#### 方式2：交互式程序
```bash
cd question1_string_compression
java -cp bin StringCompressionMain
```

**交互过程：**
```
╔════════════════════════════════════════╗
║      字符串压缩与解压缩工具            ║
╚════════════════════════════════════════╝

请选择操作:
1. 压缩字符串
2. 解压缩字符串
3. 完整测试（压缩->解压->验证）
4. 退出程序

请输入选择 (1-4): 3

请输入测试字符串: xxxyyyyyyz

╔════════════════════════════════════════╗
║          完整测试结果                  ║
╠════════════════════════════════════════╣
║ 原始字符串: xxxyyyyyyz                 ║
║ 压缩字符串: 3x6yz                      ║
║ 解压字符串: xxxyyyyyyz                 ║
╠════════════════════════════════════════╣
║ 一致性验证: ✓ PASS                    ║
╚════════════════════════════════════════╝
```

### 第二题：文件解析与树形结构

```bash
cd question2_tree_parsing
java -cp bin TreeParsingMain
```

**交互过程：**
```
╔════════════════════════════════════════╗
║      文件解析与树形结构转换工具        ║
╚════════════════════════════════════════╝

请输入数据文件路径 (或按Enter使用默认: data.txt): 
[按Enter使用默认文件]

[1/3] 正在解析文件...
✓ 成功解析 10 条记录

[2/3] 正在构建树结构...
✓ 树结构构建完成

[3/3] 正在转换为JSON格式...
✓ JSON转换完成

═══════════════════════════════════════════════════════════
JSON 输出结果:
═══════════════════════════════════════════════════════════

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
    ... (更多内容)
  ]
}

═══════════════════════════════════════════════════════════

是否保存到文件？(y/n): y
✓ 已保存到: output.json
```

### 第三题：并行处理

#### 方式1：性能测试
```bash
cd question3_parallel_processing
java -cp bin ParallelProcessingTest
```

**预期输出：**
```
╔════════════════════════════════════════════════════════╗
║       并行处理性能对比测试                             ║
╚════════════════════════════════════════════════════════╝

测试配置:
  • 数据项数: 6
  • 线程数: 3
  • 每项耗时: 1000 ms

【测试1】使用FixedThreadPool处理

[线程: pool-1-thread-1] 开始处理: Data{id=1, name='Data_1'}
[线程: pool-1-thread-2] 开始处理: Data{id=2, name='Data_2'}
[线程: pool-1-thread-3] 开始处理: Data{id=3, name='Data_3'}
[线程: pool-1-thread-1] 完成处理: Data{id=1, name='Data_1'}
[线程: pool-1-thread-2] 完成处理: Data{id=2, name='Data_2'}
[线程: pool-1-thread-3] 完成处理: Data{id=3, name='Data_3'}
[线程: pool-1-thread-1] 开始处理: Data{id=4, name='Data_4'}
[线程: pool-1-thread-2] 开始处理: Data{id=5, name='Data_5'}
[线程: pool-1-thread-3] 开始处理: Data{id=6, name='Data_6'}
[线程: pool-1-thread-1] 完成处理: Data{id=4, name='Data_4'}
[线程: pool-1-thread-2] 完成处理: Data{id=5, name='Data_5'}
[线程: pool-1-thread-3] 完成处理: Data{id=6, name='Data_6'}

  ⏱ 总耗时: 2100 ms

... (更多测试)

╔════════════════════════════════════════════════════════╗
║              性能对比总结                              ║
╠════════════════════════════════════════════════════════╣
║ 方案1 (FixedThreadPool): 2100 ms                      ║
║ 方案2 (CountDownLatch):  2100 ms                      ║
║ 方案3 (Parallel Stream): 2100 ms                      ║
╠════════════════════════════════════════════════════════╣
║ 预期耗时（理想情况）: 2000 ms                         ║
╚════════════════════════════════════════════════════════╝
```

#### 方式2：交互式程序
```bash
cd question3_parallel_processing
java -cp bin ParallelProcessingMain
```

**交互过程：**
```
╔════════════════════════════════════════╗
║      数据并行处理演示程序              ║
╚════════════════════════════════════════╝

请选择处理方案:
1. 线程池处理（推荐，Java 1.8+）
2. CountDownLatch处理
3. Parallel Stream处理（Java 8+）
4. 退出程序

请输入选择 (1-4): 1

请输入数据项数量 (默认5): 6
请输入线程数 (默认3): 3

╔════════════════════════════════════════╗
║        线程池处理（FixedThreadPool）   ║
║ 数据项数: 6  线程数: 3                ║
╚════════════════════════════════════════╝

[线程: pool-1-thread-1] 开始处理: Data{id=1, name='Data_1'}
... (详细处理过程)

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
✓ 处理成功
⏱ 耗时: 2100 ms
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
```

## 一键编译脚本

### Windows (compile.bat)
```batch
@echo off
echo 编译第一题...
cd question1_string_compression
javac -d bin *.java
cd ..
echo 第一题编译完成

echo 编译第二题...
cd question2_tree_parsing
javac -d bin *.java
cd ..
echo 第二题编译完成

echo 编译第三题...
cd question3_parallel_processing
javac -d bin *.java
cd ..
echo 第三题编译完成

echo 所有项目编译完成！
pause
```

### Linux/Mac (compile.sh)
```bash
#!/bin/bash

echo "编译第一题..."
cd question1_string_compression
javac -d bin *.java
echo "第一题编译完成"
cd ..

echo "编译第二题..."
cd question2_tree_parsing
javac -d bin *.java
echo "第二题编译完成"
cd ..

echo "编译第三题..."
cd question3_parallel_processing
javac -d bin *.java
echo "第三题编译完成"
cd ..

echo "所有项目编译完成！"
```

## 常见问题

### Q: 编译时报错 "找不到符号"

**A:** 确保：
1. 所有源文件都在同一目录下
2. 使用正确的编译命令：`javac -d bin *.java`
3. Java版本≥1.8

### Q: 运行时报错 "找不到类"

**A:** 检查：
1. 是否已编译：`javac -d bin *.java`
2. 运行命令中的类名是否正确
3. 当前目录是否正确

### Q: 第二题找不到 data.txt

**A:** 确保：
1. data.txt 文件存在于 question2_tree_parsing 目录
2. 运行程序时在正确的目录
3. 或在程序中输入完整的文件路径

### Q: 第三题线程数应该设多少？

**A:** 通常设为：
- CPU核心数（推荐）
- 数据量的1/2到1/3
- 演示时可设为2-4

## 性能优化建议

### 第一题
- 使用StringBuilder而不是String拼接
- 避免频繁的正则表达式匹配

### 第二题
- 使用HashMap快速查找节点（O(1)）
- 避免重复遍历

### 第三题
- 合理设置线程池大小
- 使用CountDownLatch确保所有任务完成
- 设置合理的超时时间

## 扩展学习

### 阅读顺序
1. 先读本QUICK_START.md
2. 再读README.md
3. 最后阅读源代码和注释

### 推荐修改
1. 第一题：添加压缩率统计
2. 第二题：支持其他格式导入
3. 第三题：添加线程池监控

### 进阶主题
1. 使用FastJSON库
2. 集成Log4j日志框架
3. 添加单元测试框架（JUnit）
4. 性能基准测试（JMH）

---

祝学习愉快！如有问题，请查看README.md的常见问题部分。🎉
