package arraydemo;

public class ArrayDemo4 {
    public static void main(String[] args) {
        //动态初始化数组
        //数据类型[] 数组名 = new 数据类型[数组长度];
        //int[] arr = new int[3];
        /*定义一个数组，用来存班级中的50个学生的姓名
        学生姓名未知，等学生报道后，再进行添加。
         */
        String[] arr = new String[50];
        arr[0] = "张三";
        arr[1] = "李四";
        arr[2] = "王五";
        System.out.println(arr[0]);
        System.out.println(arr[1]);
        System.out.println(arr[2]);
        System.out.println(arr[3]);//打印出来的是默认初始化值null
        //数组默认初始化值
        //整数类型：0
        //小数类型：0.0
        //字符类型：\u0000
        //布尔类型：false
        //引用类型：null
    }
}
