package com.itheima.ifTest;

import java.util.Scanner;

public class ifTest4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入小明的成绩");
        int test =  sc.nextInt();
        if(test >= 0 && test <= 100){
            if(test >= 95 &&  test<= 100){
                System.out.println("奖励一辆自行车");
            }else if(test >= 90 && test <= 94){
                System.out.println("奖励去游乐园玩");
            }else if(test >= 80 && test <=89){
                System.out.println("奖励变形金刚玩具");
            }else{
                System.out.println("被打一顿");
            }
        }else{
            System.out.println("当前录入成绩不合法");
        }
    }
}
