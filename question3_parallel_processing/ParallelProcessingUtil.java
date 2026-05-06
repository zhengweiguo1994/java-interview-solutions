package com.interview.parallel;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * 并行处理工具类
 * 
 * 功能：
 * 1. 将顺序处理改为并行处理
 * 2. 支持多种并行方案
 * 3. 提供完整的异常处理和超时控制
 */
public class ParallelProcessingUtil {

    /**
     * 数据类（模拟业务数据）
     */
    public static class Data {
        private int id;
        private String name;

        public Data(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        @Override
        public String toString() {
            return "Data{" + "id=" + id + ", name='" + name + '\'' + '}';
        }
    }

    /**
     * 处理单个数据项
     * 
     * 模拟长时间操作（这里使用1000ms代替60000ms，便于测试）
     * 
     * @param data 数据项
     */
    public static void process(Data data) {
        try {
            System.out.println("[线程: " + Thread.currentThread().getName() + "] 开始处理: " + data);
            Thread.sleep(1000);  // 模拟耗时操作
            System.out.println("[线程: " + Thread.currentThread().getName() + "] 完成处理: " + data);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("处理被中断: " + data);
        }
    }

    /**
     * 方案一：使用线程池进行并行处理（推荐）
     * 
     * @param dataList 数据列表
     * @param threadCount 线程数
     * @param timeoutSeconds 超时时间（秒）
     * @return 是否所有任务都完成
     */
    public static boolean processListWithThreadPool(List<Data> dataList, int threadCount, int timeoutSeconds) {
        if (dataList == null || dataList.isEmpty()) {
            System.out.println("数据列表为空");
            return true;
        }

        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        try {
            // 提交所有任务
            for (Data data : dataList) {
                executor.submit(() -> process(data));
            }

            // 关闭线程池，不再接受新任务
            executor.shutdown();

            // 等待所有任务完成或超时
            boolean completed = executor.awaitTermination(timeoutSeconds, TimeUnit.SECONDS);
            if (!completed) {
                System.err.println("⚠ 处理超时，强制关闭线程池");
                executor.shutdownNow();
            }
            return completed;
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
            return false;
        }
    }

    /**
     * 方案二：使用CountDownLatch进行并行处理
     * 
     * @param dataList 数据列表
     * @param threadCount 线程数
     */
    public static void processListWithCountDownLatch(List<Data> dataList, int threadCount) {
        if (dataList == null || dataList.isEmpty()) {
            System.out.println("数据列表为空");
            return;
        }

        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        CountDownLatch latch = new CountDownLatch(dataList.size());

        try {
            // 提交任务
            for (Data data : dataList) {
                executor.submit(() -> {
                    try {
                        process(data);
                    } finally {
                        latch.countDown();
                    }
                });
            }

            // 等待所有任务完成
            System.out.println("\n正在等待所有任务完成...");
            boolean completed = latch.await(60, TimeUnit.SECONDS);
            if (completed) {
                System.out.println("✓ 所有任务已完成");
            } else {
                System.out.println("✗ 部分任务超时");
            }
        } catch (InterruptedException e) {
            System.err.println("等待被中断");
            Thread.currentThread().interrupt();
        } finally {
            executor.shutdownNow();
        }
    }

    /**
     * 方案三：使用parallel stream进行并行处理（Java 8+）
     * 
     * @param dataList 数据列表
     */
    public static void processListWithParallelStream(List<Data> dataList) {
        if (dataList == null || dataList.isEmpty()) {
            System.out.println("数据列表为空");
            return;
        }

        System.out.println("\n使用 Parallel Stream 处理:");
        dataList.parallelStream().forEach(ParallelProcessingUtil::process);
    }
}
