package com.dl2_.fightinggame;

public class User {
    private int id;
    private String username;
    private String password;
    private String state="normal";

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }
    public User() {

    }


    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        if(3<=username.length()&&username.length()<=16){
            this.username = username;
        }else {
            System.out.println("用户名长度必须在3-16之间且只能包含字母、数字，不能是纯数字");
        }
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public String getState() {
        return state;
    }
    public void setState(String state) {
        this.state = state;
    }
}
