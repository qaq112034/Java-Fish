package Test;

public class Test2 {
    public static void main(String[] args) {
        int a = 27;
        int b = 4;
        //记录a/b的商
        int sum = 0;
        while (a >= b) {
            a = a - b;
            sum++;
        }
        System.out.println("的商为:" + sum);
        System.out.println("的余数为:" + a);
    }
}
