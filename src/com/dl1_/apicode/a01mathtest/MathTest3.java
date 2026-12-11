package com.dl1_.apicode.a01mathtest;

import java.util.Scanner;

public class MathTest3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个正整数");
        String str = sc.nextLine();
        System.out.println(main3(str));

    }
    public static boolean main3(String str) {
        int size = str.length();
        int num = 0;
        for (int i = size-1; i >= 0; i--) {
            num +=(str.charAt(i)-'0')*Math.pow(10,size-1-i);
        }
        System.out.println(num);
        int res = 0;
        for (int i = 0; i < size; i++) {
            res +=Math.pow((str.charAt(i)-'0'),size);
        }
        System.out.println(res);
        if (res == num) {
            System.out.println("是自幂数");
            return true;
        } else {
            System.out.println("不是自幂数");
            return false;
        }

    }
}
