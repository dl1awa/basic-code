package com.dl1_.apicode.a01mathtest;

public class MathTest1 {
    public static void main(String[] args) {
        //不能创建math对象
        //Math math = new Math();
        //abs,获取绝对值
        int num1 = Math.abs(-10);
        System.out.println(num1);
        //ceil,向上取整
        System.out.println(Math.ceil(3.11));
        //floor,向下取整
        System.out.println(Math.floor(3.11));
        //round,四舍五入
        System.out.println(Math.round(3.11));
        System.out.println(Math.round(3.55));
        //max,获取最大值
        System.out.println(Math.max(3, 5));
        //min,获取最小值
        System.out.println(Math.min(3, 5));
        //pow,获取指数
        System.out.println(Math.pow(2, 3));
        System.out.println(Math.pow(16,-0.5));
        System.out.println(Math.pow(4,0.5));
        System.out.println(Math.pow(8,1/3));
        //sqrt,获取平方根
        System.out.println(Math.sqrt(4));
        //cbrt,获取立方根
        System.out.println(Math.cbrt(8));
        //random,获取随机数
        //0-1之间的随机数
        //[0.0,1.0)
        System.out.println(Math.random());
    }
}
