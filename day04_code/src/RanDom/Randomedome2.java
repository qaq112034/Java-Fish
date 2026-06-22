package RanDom;

import java.util.Random;

public class Randomedome2 {
    public static void main(String[] ages){
        Random r = new Random();
        //秘诀
        //用来生成任意数之间的随机数（如7-15）
        //1.让这个范围头尾都减去一个值，让这个范围从0开始
        //2.尾巴+1
        //3.最终的结果写在括号里，再加上第一步减去的值
   /*     for (int i = 1;i < 100; i++){
            int number = r.nextInt(9) + 7;//7-15
            System.out.println(number);
        }
    */
        for (int i = 1;i < 100;i++){
            int number = r.nextInt(101);
            System.out.println(number);
        }
    }
}
