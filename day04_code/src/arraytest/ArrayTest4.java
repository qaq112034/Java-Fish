package arraytest;

public class ArrayTest4 {
    public static void main(String[] args) {
        //数组求最值
        int[] arr = {33,5,22,41,44};
       /* int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max){
                max = arr[i];
            }
        }
        System.out.println(max);
        最大值
       */
        int min = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min){
                min = arr[i];
            }
        }
        System.out.println(min);//最小值
    }
}
