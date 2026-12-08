package com.dl2_.fightinggame;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class HeroCharacter extends Character {

    int maxHp;

    public HeroCharacter(String name, int hp, int atk, int def, int maxHp) {
        super(name, hp, atk, def);
        this.maxHp = maxHp;
    }

    public HeroCharacter() {
        super();
    }

    public int getMaxHp() {
        return maxHp;
    }

    public void setMaxHp(int maxHp) {
        this.maxHp = maxHp;
    }


    public HeroCharacter createHero(HeroCharacter hero, Scanner sc, ArrayList<User> users, int userindex) {
        System.out.println("你的角色名为:" + users.get(userindex).getUsername());
        int point = 20;
        System.out.println("请分配属性点(共20点):");
        System.out.println("1.生命值(每点+10 HP)");
        int hppoint;
        System.out.println("2.攻击值(每点+2 ATK)");
        int atkpoint;
        System.out.println("3.防御值(每点+1 DEF)");
        int defpoint;
        while (true) {
            if (point > 0) {
                System.out.println("分配点数到生命值:(剩余点数:" + point + ")");
                hppoint = sc.nextInt();
                if (point - hppoint >= 0 && hppoint >= 0) {
                    point = point - hppoint;
                    hero.setHp(hero.getHp() + hppoint * 10);
                    hero.setMaxHp(hero.getHp());
                } else {
                    System.out.println("分配点数不足或输入错误,请重新继续分配");
                    continue;
                }
            }
            if (point > 0) {
                System.out.println("分配点数到攻击值:(剩余点数:" + point + ")");
                atkpoint = sc.nextInt();
                if (point - atkpoint >= 0 && atkpoint >= 0) {
                    point = point - atkpoint;
                    hero.setAtk(hero.getAtk() + atkpoint * 2);
                } else {
                    System.out.println("分配点数不足或输入错误,请重新继续分配");
                    continue;
                }
            }
            if (point > 0) {
                System.out.println("分配点数到防御值:(剩余点数:" + point + ")");
                defpoint = sc.nextInt();
                if (point - defpoint >= 0 && defpoint >= 0) {
                    point = point - defpoint;
                    hero.setDef(hero.getDef() + defpoint);
                } else {
                    System.out.println("分配点数不足或输入错误,请重新继续分配");
                    continue;
                }
            }
            if (point == 0) {
                return hero;
            }
        }
    }

    public void attack1(HeroCharacter hero, EnemyCharacter enemy) {
        if (hero.getAtk() - enemy.getDef() < 1) {
            System.out.println(hero.getName() + "你对" + enemy.getName() + "使用普通攻击,伤害值:1");
            enemy.setHp(enemy.getHp() - 1);
            return;
        } else {
            System.out.println(hero.getName() + "你对" + enemy.getName() + "使用普通攻击,伤害值:" + (hero.getAtk() - enemy.getDef()));
            enemy.setHp(enemy.getHp() - (hero.getAtk() - enemy.getDef()));
        }
        if (enemy.getHp() <= 0) {
            System.out.println(enemy.getName() + "被" + hero.getName() + "击败");
            enemy.setHp(0);
        }
    }

    public void attack2(HeroCharacter hero, EnemyCharacter enemy) {
        if (hero.getAtk() * 1.8 - enemy.getDef() < 1) {
            System.out.println(hero.getName() + "你对" + enemy.getName() + "使用强力一击,消耗10生命,伤害值:1");
            hero.setHp(hero.getHp() - 10);
            enemy.setHp(enemy.getHp() - 1);
        } else {
            System.out.println(hero.getName() + "你对" + enemy.getName() + "使用强力一击,消耗10生命,伤害值:" + (int) (hero.getAtk() * 1.8 - enemy.getDef()));
            hero.setHp(hero.getHp() - 10);
            enemy.setHp(enemy.getHp() - (int) (hero.getAtk() * 1.8 - enemy.getDef()));
        }
        if (enemy.getHp() <= 0) {
            System.out.println(enemy.getName() + "被" + hero.getName() + "击败");
            enemy.setHp(0);
        }
    }

    public void attack3(HeroCharacter hero, EnemyCharacter enemy, Random r) {
        System.out.println(hero.getName() + "你使用生命汲取,消耗10生命,恢复0-20生命:");
        hero.setHp(hero.getHp() - 10 + r.nextInt(21));
        if (hero.getHp() > hero.getMaxHp()) {
            hero.setHp(hero.getMaxHp());
        }
    }

}
