package com.interview.parallel;

import java.util.ArrayList;
import java.util.List;

/**
 * 并行处理性能对比测试
 * 
 * 对比三种方案的性能差异
 */
public class ParallelProcessingTest {

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║       并行处理性能对比测试                             ║");
        System.out.println("╚════════════════════════════════════════════════════════╝\n");

        // 测试配置
        int dataCount = 6;
        int threadCount = 3;

        List<ParallelProcessingUtil.Data> testData = createTestData(dataCount);

        System.out.println("测试配置:");
        System.out.println("  • 数据项数: " + dataCount);
        System.out.println("  • 线程数: " + threadCount);
        System.out.println("  • 每项耗时: 1000 ms\n");

        // 测试1：线程池处理
        System.out.println("\n【测试1】使用FixedThreadPool处理\n");
        long start1 = System.currentTimeMillis();
        ParallelProcessingUtil.processListWithThreadPool(new ArrayList<>(testData), threadCount, 120);
        long duration1 = System.currentTimeMillis() - start1;
        System.out.println("  ⏱ 总耗时: " + duration1 + " ms\n");

        // 等待一下
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 测试2：CountDownLatch处理
        System.out.println("【测试2】使用CountDownLatch处理\n");
        long start2 = System.currentTimeMillis();
        ParallelProcessingUtil.processListWithCountDownLatch(new ArrayList<>(testData), threadCount);
        long duration2 = System.currentTimeMillis() - start2;
        System.out.println("  ⏱ 总耗时: " + duration2 + " ms\n");

        // 等待一下
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 测试3：Parallel Stream处理
        System.out.println("【测试3】使用Parallel Stream处理\n");
        long start3 = System.currentTimeMillis();
        ParallelProcessingUtil.processListWithParallelStream(new ArrayList<>(testData));
        long duration3 = System.currentTimeMillis() - start3;
        System.out.println("  ⏱ 总耗时: " + duration3 + " ms\n");

        // 性能对比
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║              性能对比总结                              ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║ 方案1 (FixedThreadPool): " + padRight(duration1 + " ms", 30) + "║");
        System.out.println("║ 方案2 (CountDownLatch): " + padRight(duration2 + " ms", 31) + "║");
        System.out.println("║ 方案3 (Parallel Stream): " + padRight(duration3 + " ms", 31) + "║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        System.out.println("║ 预期耗时（理想情况）: " + padRight((1000 * dataCount / threadCount) + " ms", 25) + "║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
    }

    /**
     * 创建测试数据
     */
    private static List<ParallelProcessingUtil.Data> createTestData(int count) {
        List<ParallelProcessingUtil.Data> dataList = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            dataList.add(new ParallelProcessingUtil.Data(i, "Data_" + i));
        }
        return dataList;
    }

    /**
     * 字符串右对齐补全空格
     */
    private static String padRight(String str, int length) {
        return String.format("%-" + length + "s", str);
    }
}
