package com.dl2_.fightinggame;

import java.util.ArrayList;
import java.util.Scanner;

public class Register {
    public void register(ArrayList<User> users, Scanner sc) {
        System.out.println("开始注册账号");
        User user = new User();
        //用户名注册
        while (true) {
            System.out.println("请输入你的用户名");
            user.setUsername(sc.next());
            if (user.getUsername().equals("错误")) {
            } else {
                System.out.println("用户名注册成功");
                System.out.println("你的用户名为：" + user.getUsername());
                break;
            }
        }

        //密码注册
        while (true) {
            System.out.println("请输入你的密码");
            user.setPassword(sc.next());
            if (user.getPassword().equals("错误")) {
            } else {
                break;
            }
        }

        //确认密码
        System.out.println("请确认你的密码");
        while (true) {
            String confirmPassword = sc.next();
            if (!confirmPassword.equals(user.getPassword())) {
                System.out.println("两次密码不一致，请重新输入");
            } else {
                System.out.println("密码确认成功");
                break;
            }
        }
        System.out.println("注册成功");
        String userid = "heima";
        user.setId(userid);
        users.add(user);
    }
}
