package arraydemo;

public class ArrayDemo3 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,};
        /*
        System.out.println(arr[0]);
        System.out.println(arr[1]);
        System.out.println(arr[2]);
        System.out.println(arr[3]);
        System.out.println(arr[4]);
        */
        //利用循环改进代码
        //开始条件：0
        //结束条件：数组长度 -1 （最大索引）
        /*for (int i = 0; i < 5; i++){
            System.out.println(arr[i]);

        }

         */

        //在Java中关于数组长度属性，lenght
        //调用方法：数组名.length
        //System.out.println(arr.length);
        for (int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);
        }
        //扩展：
        //自动的快速生成数组的遍历方式
        //idea提供
        //数组名.fori
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
