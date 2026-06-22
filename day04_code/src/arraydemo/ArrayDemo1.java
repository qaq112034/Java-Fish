package arraydemo;

public class ArrayDemo1 {
    public static void main(String[] args) {
        //格式：
        //静态初始化
        //完整格式：
        //数据类型[] 数组名称 = new 数据类型[]{元素1,元素2,元素3...};
        //简化格式：
        //数据类型[] 数组名称 = {元素1,元素2,元素3...};
        int[] arr1 = new int[]{11,12,13,14,15};
        int[] arr2 = {11,12,13,14,15};
        String[] arr3 = new String[]{"zhangsan","lisi","wangwu",};
        String[] arr4 = {"zhangsan","lisi","wangwu"};
        double[] arr5 = new double[]{1.93,1.77,1.84,1.69};
        double[] arr6 = {1.93,1.77,1.84,1.69};
    }
}
