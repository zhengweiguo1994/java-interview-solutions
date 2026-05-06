package com.interview.parallel;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * 并行处理交互式主程序
 * 
 * 演示三种并行处理方案，对比性能差异
 */
public class ParallelProcessingMain {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║      数据并行处理演示程序              ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        while (true) {
            System.out.println("请选择处理方案:");
            System.out.println("1. 线程池处理（推荐，Java 1.8+）");
            System.out.println("2. CountDownLatch处理");
            System.out.println("3. Parallel Stream处理（Java 8+）");
            System.out.println("4. 退出程序");
            System.out.print("\n请输入选择 (1-4): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    demonstrateThreadPool(scanner);
                    break;
                case "2":
                    demonstrateCountDownLatch(scanner);
                    break;
                case "3":
                    demonstrateParallelStream(scanner);
                    break;
                case "4":
                    System.out.println("\n感谢使用，再见！");
                    scanner.close();
                    return;
                default:
                    System.out.println("❌ 无效的选择，请重新输入\n");
            }
        }
    }

    /**
     * 演示线程池处理
     */
    private static void demonstrateThreadPool(Scanner scanner) {
        System.out.print("\n请输入数据项数量 (默认5): ");
        String countStr = scanner.nextLine().trim();
        int count = countStr.isEmpty() ? 5 : Integer.parseInt(countStr);

        System.out.print("请输入线程数 (默认3): ");
        String threadStr = scanner.nextLine().trim();
        int threadCount = threadStr.isEmpty() ? 3 : Integer.parseInt(threadStr);

        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║        线程池处理（FixedThreadPool）   ║");
        System.out.println("║ 数据项数: " + count + "  线程数: " + threadCount);
        System.out.println("╚════════════════════════════════════════╝\n");

        List<ParallelProcessingUtil.Data> dataList = createTestData(count);
        long startTime = System.currentTimeMillis();

        boolean success = ParallelProcessingUtil.processListWithThreadPool(dataList, threadCount, 120);

        long duration = System.currentTimeMillis() - startTime;
        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("✓ 处理" + (success ? "成功" : "超时"));
        System.out.println("⏱ 耗时: " + duration + " ms");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
    }

    /**
     * 演示CountDownLatch处理
     */
    private static void demonstrateCountDownLatch(Scanner scanner) {
        System.out.print("\n请输入数据项数量 (默认5): ");
        String countStr = scanner.nextLine().trim();
        int count = countStr.isEmpty() ? 5 : Integer.parseInt(countStr);

        System.out.print("请输入线程数 (默认3): ");
        String threadStr = scanner.nextLine().trim();
        int threadCount = threadStr.isEmpty() ? 3 : Integer.parseInt(threadStr);

        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║      CountDownLatch处理              ║");
        System.out.println("║ 数据项数: " + count + "  线程数: " + threadCount);
        System.out.println("╚════════════════════════════════════════╝\n");

        List<ParallelProcessingUtil.Data> dataList = createTestData(count);
        long startTime = System.currentTimeMillis();

        ParallelProcessingUtil.processListWithCountDownLatch(dataList, threadCount);

        long duration = System.currentTimeMillis() - startTime;
        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("✓ 处理完成");
        System.out.println("⏱ 耗时: " + duration + " ms");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
    }

    /**
     * 演示Parallel Stream处理
     */
    private static void demonstrateParallelStream(Scanner scanner) {
        System.out.print("\n请输入数据项数量 (默认5): ");
        String countStr = scanner.nextLine().trim();
        int count = countStr.isEmpty() ? 5 : Integer.parseInt(countStr);

        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║      Parallel Stream处理              ║");
        System.out.println("║ 数据项数: " + count);
        System.out.println("╚════════════════════════════════════════╝");

        List<ParallelProcessingUtil.Data> dataList = createTestData(count);
        long startTime = System.currentTimeMillis();

        ParallelProcessingUtil.processListWithParallelStream(dataList);

        long duration = System.currentTimeMillis() - startTime;
        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("✓ 处理完成");
        System.out.println("⏱ 耗时: " + duration + " ms");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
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
}
