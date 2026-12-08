package com.dl2_.fightinggame;

import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<User> users = new ArrayList<>();
        ArrayList<HeroCharacter> heros = new ArrayList<>();
        ArrayList<EnemyCharacter> enemies = new ArrayList<>();
        enemies.add(EnemyCharacter.ENEMY1);
        enemies.add(EnemyCharacter.ENEMY2);
        enemies.add(EnemyCharacter.ENEMY3);
        enemies.add(EnemyCharacter.ENEMY4);

        int exit = 0;
        int userindex = -1;
        while (true) {
            System.out.println("╔════════════════════════════════╗");
            System.out.println("    🎮 欢迎来到文字格斗游戏 🎮   ");
            System.out.println("╚════════════════════════════════╝");
            System.out.println("请选择操作：1登录 2注册 3退出");
            int choice = sc.nextInt();
            //登录模块
            if (choice == 1) {
                Login l  = new Login();
                int i=l.login(users,sc);
                if(i == -1){
                    continue;
                }else {
                    userindex = i;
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
                exit = 1;
                break;

            } else {
                System.out.println("没有这个选项，请重新选择");
            }
        }
        if(exit == 1){
            System.out.println("谢谢使用");
        }else{
            System.out.println("登录成功~");
            FightingGame fg = new FightingGame();
            HeroCharacter hero = new HeroCharacter(users.get(userindex).getUsername(), 100, 10, 0, 100);
            hero = fg.start(users,userindex,sc,hero,enemies);
            fg.battle(users,userindex,sc,hero,enemies);
        }
    }
}
