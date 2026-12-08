package com.dl2_.fightinggame;

import java.util.Random;

public class User {
    private String id;
    private String username;
    private String password;
    private boolean state = true;
    private int failedcount = 0;//登录失败次数

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public User() {

    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        Random r = new Random();
        StringBuilder sb = new StringBuilder(id);
        for (int i = 0; i < 5; i++) {
            sb.append(r.nextInt(10));
        }
        this.id = sb.toString();
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        int count1 = 0;
        while (true) {
            //判断用户名长度是否在3-16之间
            if (username.length() < 3 || username.length() > 16) {
                count1++;
            }

            char[] usernameArr = username.toCharArray();
            int count2 = 0;
            for (int i = 0; i < usernameArr.length; i++) {
                //判断是否是字母数字
                if (usernameArr[i] >= '0' && usernameArr[i] <= '9') {

                } else if (usernameArr[i] >= 'a' && usernameArr[i] <= 'z') {

                } else if (usernameArr[i] >= 'A' && usernameArr[i] <= 'Z') {

                } else {
                    count2++;
                }
            }
            int count3 = 0;
            int shuzicount = 0;
            for (int i = 0; i < usernameArr.length; i++) {
                //判断是否全是数字
                //123456
                //123asd
                if (usernameArr[i] >= '0' && usernameArr[i] <= '9') {
                    shuzicount++;
                }
                //如果全是数字，则shuzicount等于用户名长度，所以count3++，
            }
            if (shuzicount == usernameArr.length) {
                count3++;
            }

            if (count1 == 0 && count2 == 0 && count3 == 0) {
                this.username = username;
            } else if (count1 != 0) {
                System.out.println("用户名长度必须在3-16之间");
                this.username = "错误";
            } else if (count2 != 0) {
                System.out.println("用户名只能包含字母数字");
                this.username = "错误";
            } else if (count3 != 0) {
                System.out.println("用户名不能全为数字");
                this.username = "错误";
            }
            break;
        }
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        int count1 = 0;
        while (true) {
            //判断密码长度是否在3-8之间
            if (password.length() < 3 || password.length() > 8) {
                count1++;
            }
            char[] passwordArr = password.toCharArray();
            //判断密码是否是字母数字
            int count2 = 0;
            for (int i = 0; i < passwordArr.length; i++) {
                if (passwordArr[i] >= '0' && passwordArr[i] <= '9') {

                } else if (passwordArr[i] >= 'a' && passwordArr[i] <= 'z') {

                } else if (passwordArr[i] >= 'A' && passwordArr[i] <= 'Z') {

                } else {
                    count2++;
                }
            }
            int count3 = 0;
            int shuzicount = 0;
            for (int i = 0; i < passwordArr.length; i++) {
                //判断是否全是数字
                //123456
                //123asd
                if (passwordArr[i] >= '0' && passwordArr[i] <= '9') {
                    shuzicount++;
                }
            }
            if (shuzicount == passwordArr.length) {
                count3++;
            }
            int count4 = 0;
            int zimucount = 0;
            for (int i = 0; i < passwordArr.length; i++) {
                //判断是否全是字母
                if (passwordArr[i] >= 'a' && passwordArr[i] <= 'z') {
                    zimucount++;
                }
                if (passwordArr[i] >= 'A' && passwordArr[i] <= 'Z') {
                    zimucount++;
                }
            }
            if (zimucount == passwordArr.length) {
                count4++;
            }

            if (count1 == 0 && count2 == 0 && count3 == 0 && count4 == 0) {
                this.password = password;
            } else if (count1 != 0) {
                System.out.println("密码长度必须在3-8之间");
                this.password = "错误";
            } else if (count2 != 0) {
                System.out.println("密码只能包含字母数字");
                this.password = "错误";
            } else if (count3 != 0) {
                System.out.println("密码不能全为数字");
                this.password = "错误";
            } else if (count4 != 0) {
                System.out.println("密码不能全为字母");
                this.password = "错误";
            }
            break;
        }
    }

    public boolean getState() {
        return state;
    }

    public void setState(boolean state) {
        this.state = state;
    }

    public int getFailedcount() {
        return failedcount;
    }

    public void setFailedcount(int failedcount) {
        this.failedcount = failedcount;
    }
}
