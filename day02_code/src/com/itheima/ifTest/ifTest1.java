package com.itheima.ifTest;

import java.util.Scanner;
/*需求：键盘录入一个整数，表示身上的钱。
如果大于等于100块，就吃网红餐厅。
否则就吃经济实惠的沙县小吃。
 */
public class ifTest1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入您身上的钱：");
        int money = sc.nextInt();
        if(money >= 100){
            System.out.println("吃网红餐厅");
        }else{
            System.out.println("吃沙县小吃");}
    }
}
