package Test;

public class Test1 {
    public static void main(String[] args) {
        int x = 1123211;
        //记录倒过来之后的结果
        int num = 0;
        //记录X原来的值
        int temp = x;
        while(x != 0){
            //从右往左获取每一位数字
            int ge = x % 10;
            //修改x记录的值
            x = x / 10;
            //将获取的数字拼接到num中
            num = num * 10 + ge;
        }
        System.out.println(num);
        System.out.println(num == temp);
    }
}
