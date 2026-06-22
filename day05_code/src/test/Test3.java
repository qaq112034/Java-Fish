package test;

public class Test3 {
    public static void main(String[] args) {
        double area1 = compare(10,20);
        double area2 = compare(10,18);
        if(area1>area2){
            System.out.println("第一个长方形面积大");
        }else if(area1<area2){
            System.out.println("第二个长方形面积大");
        }else{
            System.out.println("两个长方形面积相等");
        }
    }
    public static double compare(double len, double width){
        double area = len * width;
        return area;
    }

}
