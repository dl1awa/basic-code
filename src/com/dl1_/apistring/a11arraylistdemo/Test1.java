package com.dl1_.apistring.a11arraylistdemo;

import java.util.ArrayList;

public class Test1 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("aaa");
        list.add("bbb");
        list.add("ccc");
        boolean res =list.add("ddd");
        System.out.println(list);
        System.out.println(res);
        //索引范围[0,size] size为集合的大小
        //索引超出范围会报错
        //索引为size时，会添加到集合的末尾
        list.add(0,"000");
        System.out.println(list);
        list.remove(0);
        System.out.println(list);
        list.set(0,"000");
        System.out.println(list);
        String s0=list.get(0);
        System.out.println(s0);
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i)+" ");
        }
    }
}
