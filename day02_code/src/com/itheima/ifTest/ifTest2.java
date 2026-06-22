package com.itheima.ifTest;

import java.util.Scanner;

public class ifTest2 {
    public static void main(String[] ages){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个整数表示用户实际支付的钱");
        int money = sc.nextInt();
        if(money >= 600){
            System.out.println("支付成功");
        }else{
            System.out.println("支付失败");
        }
    }
}
