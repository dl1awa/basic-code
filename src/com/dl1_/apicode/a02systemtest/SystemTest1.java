package com.dl1_.apicode.a02systemtest;


public class SystemTest1 {
    public static void main(String[] args) {
        // 获取当前时间戳 单位：毫秒 1970年1月1日8时0分0秒0毫秒（东八区）
        System.out.println(System.currentTimeMillis());
        // 数组复制
        int[] arr1 = {1,2,3,4,5};
        int[] arr2 = new int[arr1.length];
        System.arraycopy(arr1, 0, arr2, 0, arr1.length);
        for (int i = 0; i < arr2.length; i++) {
            System.out.println(arr2[i]);
        }

        int[] arr3 = {4,5,6,7};
        int[] arr4 = new int[10];
        System.arraycopy(arr3, 0, arr4, 5, 4);
        for (int i = 0; i < arr4.length; i++) {
            System.out.print(arr4[i] + " ");
        }


        // 退出程序
        // 0 表示正常退出
        // 非 0 表示异常退出
        System.exit(0);
        System.out.println("程序结束");
    }
}
