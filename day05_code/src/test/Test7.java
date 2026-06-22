package test;

public class Test7 {
    //定义一个方法判断数组中的某一个数是否存在，将结果返回给调用处
    public static void main(String[] args) {
        int[] arr = {1,2,44,51,13,63,61,92};
        boolean flag = contains(arr,134);
        System.out.println(flag);
    }
    public static boolean contains(int[] arr,int number){
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] == number){
                return true;
            }
        }
        return false;
    }
}
