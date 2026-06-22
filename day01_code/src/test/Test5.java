package test;

public class Test5 {
    public static void main(String[] ages){
        boolean isLightRed = false;
        boolean isLightGreen = false;
        boolean isLightYellow = true;
        if(isLightGreen){
            System.out.println("Go");
        }else if(isLightRed){
            System.out.println("Stop");
        }else if(isLightYellow){
            System.out.println("Wait");
        }
    }
}
