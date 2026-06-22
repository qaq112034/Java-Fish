package arraytest;

public class ArrayTest1 {
    /*
    定义一个数组，存储1,2,3,4,5
    求出数组里面所有数据的和
     */
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        System.out.println(sum);
    }
}
