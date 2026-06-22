package arraytest;

import java.util.Random;

public class ArrayTest5 {
    /*
    定义一个数组，用来存储10个1-100之间的随机数
    求出这10个随机数的和
    求出这10个随机数的平均值
    统计有多少个随机数小于平均值
     */
    public static void main(String[] args) {
        Random r = new Random();
        int[] arr = new int[10];
        for (int i = 0; i < arr.length; i++) {
            int number = r.nextInt(100) + 1;
            arr[i] = number;
        }
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        System.out.println("数组的和为：" + sum);
        double avg = sum / arr.length;
        System.out.println("数组的平均值为：" + avg);
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < avg){
                count++;
            }
        }
        System.out.println("在数组中，一共有" + count + "个元素小于平均值");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
