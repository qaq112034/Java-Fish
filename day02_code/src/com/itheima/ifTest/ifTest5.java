package com.itheima.ifTest;

import java.util.Scanner;

public class ifTest5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int price = 1000;
        System.out.println("请输入会员等级");
        int level = sc.nextInt();
        if(level >= 1 && level <=3){
            if(level == 1){
                System.out.println("实际支付:" + (price*0.9));
            }else if (level == 2){
                System.out.println("实际支付:" + (price*0.8));
            }else if (level == 3){
                System.out.println("实际支付:" + (price*0.7));
            }
        }else {
            System.out.println("实际支付:" + price);
        }
    }
}
