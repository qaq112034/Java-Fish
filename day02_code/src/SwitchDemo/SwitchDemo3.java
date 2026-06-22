package SwitchDemo;


/*
case穿透
    1.如果switch语句中的case语句没有break语句，那么程序会继续执行下一个case语句，
    直到遇到break语句为止
 */

public class SwitchDemo3 {
    public static void main(String[] args) {
        int number = 100;
        switch (number) {
            default:
                System.out.println("number is not 1, 10, 20");
                //break;
            case 1:
                System.out.println("number is 1");
                break;
            case 10:
                System.out.println("number is 10");
                // break;
            case 20:
                System.out.println("number is 20");
                // break;
        }
    }
}

