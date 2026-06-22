package arraytest;

import java.util.Random;

public class ArrayTest8 {
    public static void main(String[] args) {
        //定义一个数组，存储1~5
        //要求将数组里面的元素值打乱顺序
    int[] arr = {1,2,3,4,5};
    Random r = new Random();
        for (int i = 0; i < arr.length; i++) {
            int randomIndex = r.nextInt(arr.length);
            int temp = arr[i];
            arr[i] = arr[randomIndex];
            arr[randomIndex] = temp;
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
