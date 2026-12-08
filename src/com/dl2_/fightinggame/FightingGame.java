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
        System.out.println("初始属性:" + hero.getName() + " [HP:" + hero.getHp() + "/" + hero.getMaxHp() + ",ATK:" + hero.getAtk() + ",DEF:" + hero.getDef() + "]");
        System.out.println("拥有技能:普通攻击,强力一击,生命汲取");
        System.out.println("=======================");
        return hero;
    }

    int battleNumber = 0;
    int enemyIndex = -1;

    public void battle(ArrayList<User> users, int userindex, Scanner sc, HeroCharacter hero, ArrayList<EnemyCharacter> enemies) {
        while (true) {//场次循环
            int roundcount = 0;
            battleNumber++;
            enemyIndex++;
            if (enemyIndex >= enemies.size()) {
                enemyIndex = enemyIndex-enemies.size();
            }
            System.out.println("⚔ 第 " + battleNumber + " 场战斗开始！对手: " + enemies.get(enemyIndex).getName());
            System.out.println("-------------------");
            while (true) {//回合循环
                roundcount++;
                System.out.println("第 " + roundcount + " 回合开始");
                System.out.println(hero.getName() + ": " + hero.getHp() + "/" + hero.getMaxHp());
                System.out.println(enemies.get(enemyIndex).getName() + ": " + enemies.get(enemyIndex).getHp() + "/" + enemies.get(enemyIndex).getMaxHp());
                //我方回合
                System.out.println("====你的回合====");
                System.out.println("1.普通攻击");
                System.out.println("2.强力一击(消耗10 HP)");
                System.out.println("3.生命汲取(消耗10 HP,恢复生命)");
                while (true) {//我方选择行动循环
                    System.out.println("选择行动:");
                    int choice = sc.nextInt();
                    if (choice == 1) {
                        hero.attack1(hero, enemies.get(enemyIndex));
                    } else if (choice == 2) {
                        if (hero.getHp() <= 10) {
                            System.out.println("你生命不足,无法使用强力一击");
                            continue;
                        }
                        hero.attack2(hero, enemies.get(enemyIndex));

                    } else if (choice == 3) {
                        if (hero.getHp() <= 10) {
                            System.out.println("你生命不足,无法使用生命汲取");
                            continue;
                        }
                        hero.attack3(hero, enemies.get(enemyIndex), r);
                    } else {
                        System.out.println("无效选择,请重新选择");
                        continue;
                    }
                    break;
                }
                //血量判断，判断对手是否被击败
                if (enemies.get(enemyIndex).getHp() <= 0) {
                    System.out.println("你击败了对手");
                    for (int i = 0; i < enemies.size(); i++) {
                        enemies.get(i).setMaxHp(enemies.get(i).getMaxHp() + 10);
                        enemies.get(i).setHp(enemies.get(i).getMaxHp());
                        enemies.get(i).setAtk(enemies.get(i).getAtk() + 3);
                        enemies.get(i).setDef(enemies.get(i).getDef() + 2);
                    }
                    int hpup = r.nextInt(20, 41);
                    hero.setHp(hero.getHp() + hpup);
                    if (hero.getHp() > hero.getMaxHp()) {
                        hero.setHp(hero.getMaxHp());
                    }
                    System.out.println("你恢复了" + hpup + "点生命，当前生命值为" + hero.getHp() + "/" + hero.getMaxHp());
                    break;
                }
                //敌方回合
                System.out.println("====" + enemies.get(enemyIndex).getName() + "的回合====");
                if (enemyIndex == 0) {
                    enemies.get(enemyIndex).attack1(enemies.get(enemyIndex), hero, r);
                    if (hero.getHp() <= 0) {
                        System.out.println("你被击败了");
                        System.out.println("战斗结束，你击败了" + (battleNumber-1) + "个敌人");
                        return;
                    }
                } else if (enemyIndex == 1) {
                    enemies.get(enemyIndex).attack2(enemies.get(enemyIndex), hero, r);
                    if (hero.getHp() <= 0) {
                        System.out.println("你被击败了");
                        System.out.println("战斗结束，你击败了" + (battleNumber-1) + "个敌人");
                        return;
                    }
                } else if (enemyIndex == 2) {
                    enemies.get(enemyIndex).attack3(enemies.get(enemyIndex), hero, r);
                    if (hero.getHp() <= 0) {
                        System.out.println("你被击败了");
                        System.out.println("战斗结束，你击败了" + (battleNumber-1) + "个敌人");
                        return;
                    }
                } else if (enemyIndex == 3) {
                    enemies.get(enemyIndex).attack4(enemies.get(enemyIndex), hero, r);
                    if (hero.getHp() <= 0) {
                        System.out.println("你被击败了");
                        System.out.println("战斗结束，你击败了" + (battleNumber-1) + "个敌人");
                        return;
                    }
                }
            }
            if (battleNumber != 0 && battleNumber % 3 == 0) {
                hero.setMaxHp(hero.getMaxHp() + 30);
                hero.setHp(hero.getHp() + 30);
                hero.setAtk(hero.getAtk() + 5);
                hero.setDef(hero.getDef() + 3);
                System.out.println("你胜利了三次，属性提升");
                System.out.println("当前属性值:" + hero.getName() + " [HP:" + hero.getHp() + "/" + hero.getMaxHp() + ",ATK:" + hero.getAtk() + ",DEF:" + hero.getDef() + "]");
            }
            System.out.println("-------------------");
            System.out.println("是否进行下一场战斗(y/n)");
            while (true) {
                String s = sc.next();
                if (s.equals("y")) {
                    break;
                } else if (s.equals("n")) {
                    System.out.println("游戏结束");
                    System.out.println("你击败了" + battleNumber + "个敌人");
                    return;
                } else {
                    System.out.println("无效选择,请重新选择");
                }
            }
        }
    }
}
