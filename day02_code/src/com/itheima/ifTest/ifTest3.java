package com.itheima.ifTest;

import java.util.Scanner;

public class ifTest3 {
    public static void main(String[] ages){
        /*需求：键盘录入一个整数，表示电影票的票号。
        假设某影院售卖了100张电影票，票的序号为1~100。
        其中奇数票号坐左边，偶数票号坐右边。
        根据不同的情况给出不同的提示：
        如果票号为奇数，打印坐左边。
        如果票号为偶数，打印坐右边。
         */
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入一个整数表示电影票的票号");
        int ticket = sc.nextInt();
        if (ticket >= 0 && ticket <= 100){
            if(ticket % 2 == 0){
                System.out.println("坐右边");
            }else{
                System.out.println("坐左边");
          }
        }
    }
}
