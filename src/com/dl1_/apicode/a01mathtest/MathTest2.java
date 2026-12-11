package com.dl1_.apicode.a01mathtest;

import java.util.Scanner;

public class MathTest2 {
    public static void main(String[] args) {
        long time = System.currentTimeMillis();
        System.out.println(time);
        System.out.println("请输入一个整数");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        main2(n);
        long time2 = System.currentTimeMillis();
        System.out.println("程序运行时间："+(time2-time)+"毫秒");
    }
        //判断质数
    public static void main2(int n) {
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                System.out.println(n+"不是质数");
                return;
            }
        }
        System.out.println(n+"是质数");
    }
}
