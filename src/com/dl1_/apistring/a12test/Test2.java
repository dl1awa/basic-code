package com.dl1_.apistring.a12test;

import java.util.ArrayList;
import java.util.Scanner;

public class Test2 {
    public static void main(String[] args) {
        Student s1 = new Student("001", "张三", 18);
        Student s2 = new Student("002", "李四", 19);
        Student s3 = new Student("003", "王五", 20);
        Student s4 = new Student("004", "赵六", 21);
        ArrayList<Student> list = new ArrayList<>();
        list.add(s1);
        list.add(s2);
        list.add(s3);
        list.add(s4);
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i).getId() + " " + list.get(i).getName() + " " + list.get(i).getAge());
        }
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入要查询的学生学号：");
        String scid = sc.nextLine();
        System.out.println(select(list, scid));


    }
    public static int select(ArrayList<Student> list, String id) {
        int index = -1;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId().equals(id)) {
                index=i;
                break;
            }
        }
        return index;
    }
}



class Student {
    private String id;
    private String name;
    private int age;

    public Student() {
    }

    public Student(String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

}

