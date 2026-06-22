package arraytest;

public class ArrayTest7 {
    public static void main(String[] args) {
        //定义一个数组，存储1~5
        //要求将数组里面的元素值交换
        //交换前：1 2 3 4 5
        //交换后：5 4 3 2 1
        int[] arr = {1,2,3,4,5};
        for(int i = 0,j = arr.length - 1; i < j; i++,j--){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
