package com.itheima.methoddemo;

public class MethodDemo5 {
    public static void main(String[] args) {
        //直接调用
        //getSum(10,20,30);


        //赋值调用
        //int result = getSum(10,20,30);
        //System.out.println(result);

        //输出调用
        //System.out.println(getSum(10,20,30));
        int sum1 = getSum(10,20,30);
        int sum2 = getSum(20,20,30);
        int sum3 = getSum(30,40,50);
        int sum4 = getSum(40,50,60);
        int sum = sum1 + sum2 + sum3 + sum4;
        System.out.println(sum);

    }
    public static int getSum(int sum1, int sum2, int sum3){
        int result = sum1 + sum2 + sum3;
        return result;
    }
}
