package com.dl2_.fightinggame;

import java.security.PublicKey;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;


public class FightingGame {
    Random r = new Random();
    public HeroCharacter start(ArrayList<User> users, int userindex, Scanner sc, HeroCharacter hero, ArrayList<EnemyCharacter> enemies) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("    🎮 " + users.get(userindex).getUsername() + "欢迎来到文字格斗游戏 🎮   ");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("创建你的角色:");
        hero.createHero(hero, sc, users, userindex);

        System.out.println("角色创建成功");
        System.out.println("初始属性:" + hero.getName() + " [HP:" + hero.getHp() + "/" + hero.getHp() + ",ATK:" + hero.getAtk() + ",DEF:" + hero.getDef() + "]");
        System.out.println("拥有技能:普通攻击,强力一击,生命汲取");
        System.out.println("=======================");
        return hero;
    }

    int battleNumber = 0;

    public void battle(ArrayList<User> users, int userindex, Scanner sc, HeroCharacter hero, ArrayList<EnemyCharacter> enemies) {
        while (true) {
            int roundcount = 0;
            battleNumber++;
            while (true) {
                System.out.println("⚔ 第 " + battleNumber + " 场战斗开始！对手: " + enemies.get(battleNumber - 1).getName());
                System.out.println("-------------------");
                roundcount++;
                System.out.println("第 " + roundcount + " 回合开始");
                System.out.println(hero.getName() + ": " + hero.getHp() + "/" + hero.getMaxHp());
                System.out.println(enemies.get(battleNumber - 1).getName() + ": " + enemies.get(battleNumber - 1).getHp() + "/" + enemies.get(battleNumber - 1).getMaxHp());
                System.out.println("====你的回合====");
                System.out.println("1.普通攻击");
                System.out.println("2.强力一击(消耗10 HP)");
                System.out.println("3.生命汲取(消耗10 HP,恢复生命)");
                System.out.println("选择行动:");
                int choice = sc.nextInt();
                if (choice == 1) {
                    hero.attack1(hero, enemies.get(battleNumber - 1));
                }else if (choice == 2) {
                    hero.attack2(hero, enemies.get(battleNumber - 1));
                }else if (choice == 3) {
                    hero.attack3(hero, enemies.get(battleNumber - 1),r);
                }
                System.out.println("===="+enemies.get(battleNumber - 1).getName()+"的回合====");

            }
        }

    }
}
