package com.dl1_.apicode.a04integertest;

public class IntegerTest2 {
    public static void main(String[] args) {
        Integer i = Integer.valueOf("200");
        System.out.println(i);
        // 将Integer对象转换为int类型

        int num = i.intValue();
        System.out.println(num);

        String str = "200";
        int num2 = Integer.parseInt(str);
        System.out.println(num2);

        // 将int类型转换为二进制字符串
        System.out.println(Integer.toBinaryString(10));
        // 将int类型转换为八进制字符串
        System.out.println(Integer.toOctalString(65));
        // 将int类型转换为十六进制字符串
        System.out.println(Integer.toHexString(999));
    }
}
