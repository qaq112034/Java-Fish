package com.itheima.methoddemo;

public class MethodDemo6 {
    // 方法的重载
    public static void main(String[] args) {
    double sum = getSum(10,20,30,40);
    System.out.println(sum);
}
    public static int getSum(int sum1, int sum2){
        return sum1 + sum2;
    }
    public static int getSum(int sum1, int sum2, int sum3){
        return sum1 + sum2 + sum3;
    }
    public static int getSum(int sum1, int sum2, int sum3, int sum4){
        return sum1 + sum2 + sum3 + sum4;
    }
    public static double getSum(double sum1, double sum2){
        return sum1 + sum2;
    }
}

