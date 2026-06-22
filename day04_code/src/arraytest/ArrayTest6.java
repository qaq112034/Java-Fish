package arraytest;

public class ArrayTest6 {
    public static void main(String[] args) {
        //定义一个数组，存储1~5
        //实现对数组中的元素进行位置的互换
        int[] arr = {1, 2, 3, 4, 5};
        int temp = arr[0];
        arr[0] = arr[arr.length-1];
        arr[arr.length-1] = temp;
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
          }
        }
    }
