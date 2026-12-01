package com.dl1_.apistring.a10arraylistdemo;

import java.util.ArrayList;

public class Test1 {
    public static void main(String[] args) {
        ArrayList list = new ArrayList();
        list.add(1);
        list.add("hello");
        list.add(new Student("张三", 18));
        list.add(new Cat("小白", "黄色"));
        System.out.println(list);
        System.out.println(list.get(1));

        ArrayList<Cat> catList = new ArrayList<>();
        catList.add(new Cat("小白", "白色"));
        catList.add(new Cat("小黄", "黄色"));
        Cat c1 = catList.get(0);
        System.out.println(catList);
        System.out.println(catList.get(0).getName());
        System.out.println(catList.get(0).getColor());


    }
}
