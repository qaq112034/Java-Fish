package Test;
/*键盘录入两个数字，表示范围。
统计这个范围中。
既能被3整除，又能被5整除数字有多少个？
 */


import java.util.Scanner;

public class forTest5 {
    public static void main(String[] args) {
        int sum = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("输入两个个整数表示范围");
        System.out.println("输入第一个数");
        int num1 = sc.nextInt();
        System.out.println("输入第二个数");
        int num2 = sc.nextInt();
        if (num1 < num2) {
            for (int i = num1; i <= num2; i++) {
                if (i % 3 == 0 && i % 5 == 0) {
                    //System.out.println(i);
                    sum = sum + 1;//sum++
                }
            }
        } else if (num1 > num2) {
            for (int i = num2; i <= num1; i++) {
                if (i % 3 == 0 && i % 5 == 0) {
                    //System.out.println(i);
                    sum = sum + 1;//sum++
                }
            }
        }
        System.out.println("一共有:" + sum + "个");
    }
}
/*


 */
