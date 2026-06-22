package ifDemo;

import java.util.Scanner;

public class ifDemo1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("输入酒量:");
        int n = sc.nextInt();
        if(n > 2){
            System.out.println("回应");
        }
    }
}
