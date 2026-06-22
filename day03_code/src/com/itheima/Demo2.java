package com.itheima;

public class Demo2 {
    public static void main(String[] ages) {
        for (int i = 1; i <= 5; i++) {
            System.out.println("小老虎在吃第" + i + "个包子");
            if (i == 3) {
                //结束循环
                break;
            }
        }
    }
}
