package SwitchDemo;

public class SwitchDemo2 {
    public static void main(String[] args) {
        /*default的位置和省略
        1.位置：default可以放在任意位置，但是建议放在最后
        2.省略：default可以省略，但是不建议省略
         */
        int number = 100;
        switch (number){
            case 1:
                System.out.println("number is 1");
                break;
            case 10:
                System.out.println("number is 10");
                break;
            case 20:
                System.out.println("number is 20");
                break;
                /*default:
                System.out.println("number is not 1, 10, 20");
                 */
        }
    }
}
