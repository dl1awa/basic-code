package com.dl2_.fightinggame;

import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<User> users = new ArrayList<>();
        while (true) {
            System.out.println("╔════════════════════════════════╗");
            System.out.println("    🎮 欢迎来到文字格斗游戏 🎮   ");
            System.out.println("╚════════════════════════════════╝");
            System.out.println("请选择操作：1登录 2注册 3退出");
            int choice = sc.nextInt();
            //登录模块
            if (choice == 1) {
                Login l  = new Login();
                if(!l.login(users,sc)){
                    continue;
                }else {
                    break;
                }
            }
            //注册模块
            else if (choice == 2) {
                Register r = new Register();
                r.register(users,sc);
                continue;
            }
            //退出模块
            else if (choice == 3) {

            } else {
                System.out.println("没有这个选项，请重新选择");
            }
        }
    }
}
