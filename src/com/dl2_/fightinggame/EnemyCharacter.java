package com.dl2_.fightinggame;

import java.util.ArrayList;


public enum EnemyCharacter {
    ENEMY1("初级战士", 80, 80, 15, 10,"猛击（150%伤害）"),
    ENEMY2("敏捷刺客", 60, 60, 20, 5,"快速攻击（2次50%伤害）"),
    ENEMY3("重装坦克", 120, 120, 10, 20,"防御姿态（下回合伤害减半）"),
    ENEMY4("神秘法师", 70, 70, 25, 8,"火球术（180%伤害）");

    private String name;
    private int hp;
    private int maxHp;
    private int atk;
    private int def;
    private String skill;

    EnemyCharacter(String name, int hp, int maxHp, int atk, int def, String skill) {
        this.name = name;
        this.hp = hp;
        this.maxHp = maxHp;
        this.atk = atk;
        this.def = def;
        this.skill = skill;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getAtk() {
        return atk;
    }

    public void setAtk(int atk) {
        this.atk = atk;
    }

    public int getDef() {
        return def;
    }

    public void setDef(int def) {
        this.def = def;
    }

    public String getSkill() {
        return skill;
    }

    public void setSkill(String skill) {
        this.skill = skill;
    }
    public int getMaxHp() {
        return maxHp;
    }
    public void setMaxHp(int maxHp) {
        this.maxHp = maxHp;
    }
}
