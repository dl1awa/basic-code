package com.dl2_.fightinggame;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        System.out.println("╔════════════════════════════════╗");
        System.out.println("    🎮 欢迎来到文字格斗游戏 🎮   ");
        System.out.println("╚════════════════════════════════╝");
        System.out.println("请选择操作：1登录 2注册 3退出");
        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();
        if (choice == 1) {

        } else if (choice == 2) {
            System.out.println("请输入你的用户名");
            String username = sc.next();
            System.out.println("请输入你的密码");
            String password = sc.next();
            System.out.println("请确认你的密码");




        } else if (choice == 3) {

        } else {
            System.out.println("没有这个选项，请重新选择");
        }

    }
}
