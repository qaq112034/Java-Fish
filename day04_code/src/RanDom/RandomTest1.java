package RanDom;

import java.util.Random;
import java.util.Scanner;

public class RandomTest1 {
    public static void main(String[] args) {
        Random r = new Random();
        int count = 0;
        int number = r.nextInt(100) + 1;
        System.out.println(number);
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("请输入你要猜的数字：");
            int guessNumber = sc.nextInt();
            count++;
            if(count == 3){
                System.out.println("恭喜你，猜对了");
                break;//保底机制
            }
            if (guessNumber > number){
                System.out.println("你猜大了");
            }else if (guessNumber < number){
                System.out.println("你猜小了");
            }else{
                System.out.println("恭喜你，猜对了");
                break;
            }
        }
    }
}
