package com.itheima.SwitchTest;

import java.util.Scanner;

public class SwitchTest2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入星期数");
        int weekday = sc.nextInt();
       /* switch (weekday){
            case 1 -> System.out.println("工作日");
            case 2 -> System.out.println("工作日");
            case 3 -> System.out.println("工作日");
            case 4 -> System.out.println("工作日");
            case 5 -> System.out.println("工作日");
            case 6 -> System.out.println("休息日");
            case 7 -> System.out.println("休息日");
            default -> System.out.println("没有这个星期数");
        }*/
        switch (weekday){
            case 1,2,3,4,5 -> System.out.println("工作日");
            case 6,7 -> System.out.println("休息日");
            default -> System.out.println("没有这个星期数");
        }

    }
}
