package RanDom;

import java.util.Random;

public class Randomdome1 {
    public static void main(String[] args) {
    Random r = new Random();
    for (int i = 1;i < 100; i++){
        int number = r.nextInt(10);
        System.out.println(number);
       }
    }
}
