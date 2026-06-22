package Test;

public class whileTest2 {
    public static void main(String[] args) {
        double height = 8844430;
        double paper = 0.1;
        int sum = 0;
        while (paper < height) {
            paper = paper * 2;//i *= 2
            sum++;
        }
        System.out.println(sum);
    }
}
