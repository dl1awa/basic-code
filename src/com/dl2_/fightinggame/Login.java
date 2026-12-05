package com.dl2_.fightinggame;

import java.util.Random;
import java.util.ArrayList;
import java.util.Scanner;


public class Login {
    public boolean login(ArrayList<User> users, Scanner sc) {
        //System.out.println(users.get(0).getId() + ' ' + users.get(0).getUsername() + ' ' + users.get(0).getPassword() + ' ' + users.get(0).getState());
        //System.out.println(users.get(1).getId() + ' ' + users.get(1).getUsername() + ' ' + users.get(1).getPassword() + ' ' + users.get(1).getState());
        System.out.println(users.size());

        //int count4 = 0;//判断账号是否被锁定

        while (true) {

            int userindex = -1;
            int count1 = 0;//判断用户名是否存在，0为不存在，1为存在
            int count2 = 0;//判断密码是否正确，0为正确，1为错误
            int count3 = 0;//判断验证码是否正确，0为正确，1为错误

            //用户名判断
            System.out.println("请输入你的用户名");
            String username = sc.next();
            for (int i = 0; i < users.size(); i++) {
                if (users.get(i).getUsername().equals(username)) {
//                    if(userindex!= i){
//                        count4 =0;
//                    }
                    userindex = i;
                    break;
                }
            }
            if (userindex == -1) {
                count1++;
                //System.out.println("用户名尚未注册");
            } else if (users.get(userindex).getState() == false) {
                System.out.println("账号已被锁定，请联系管理员");
                return false;
            } else {
                //System.out.println("用户名存在");
            }


            //密码判断
            System.out.println("请输入你的密码");
            String password = sc.next();
            if (count1 == 0) {
                if (password.equals(users.get(userindex).getPassword())) {
                } else {
                    count2++;
                }
            }


            //验证码判断
            Random r = new Random();
            StringBuilder rightcode = new StringBuilder();
            String allchar = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
            //生成四位随机字母验证码
            for (int i = 0; i < 4; i++) {
                rightcode.append(allchar.charAt(r.nextInt(52)));
            }
            //添加一位随机数字验证码
            rightcode.append(r.nextInt(10));
            //打乱验证码
            for (int i = 0; i < rightcode.length(); i++) {
                char temp = ' ';
                int index = r.nextInt(rightcode.length());
                char ch = rightcode.charAt(index);
                temp = rightcode.charAt(i);
                rightcode.setCharAt(i, ch);
                rightcode.setCharAt(index, temp);
            }

            System.out.println(rightcode.toString());
            System.out.println("请输入验证码");
            String code = sc.next();
            if (code.equals(rightcode.toString())) {
            } else {
                count3++;
            }


            if (count1 == count2 && count2 == count3 && count3 == 0) {
                System.out.println("登录成功");
                users.get(userindex).setFailedcount(0);
                return true;
            } else if (count1 != 0) {
                System.out.println("用户名尚未注册，请先注册-----");
                return false;
            } else if (count3 != 0) {
                System.out.println("验证码错误");
            } else if (count2 != 0) {
                System.out.println("密码错误");
                users.get(userindex).setFailedcount(users.get(userindex).getFailedcount() + 1);
            }

            if (users.get(userindex).getFailedcount() >= 3) {
                System.out.println("账号已被锁定，请联系管理员");
                users.get(userindex).setState(false);
                return false;
            }

        }

    }
}
