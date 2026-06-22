package arraytest;

public class ArrayTest2 {
    public static void main(String[] args) {
        /*
        定义一个数组，存储1~10
        求出数组里面所有能被3整除的元素的个数
         */
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 3 == 0){
                count++;
            }
        }
        System.out.println(count);
    }
}
