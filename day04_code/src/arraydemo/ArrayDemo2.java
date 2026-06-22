package arraydemo;

public class ArrayDemo2 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4};
        //1.索引：
        //获取数组里的元素
        //格式：  数组名[索引]
      /*  int number = arr[0];
        System.out.println(number);
        */
        System.out.println(arr[1]);
        //2.把数据存储到数组当中
        //格式：  数组名[索引] = 数据值/变量。
        //覆盖之后原来的数据不存在
        arr[1] = 100;
        System.out.println(arr[1]);

    }
}
