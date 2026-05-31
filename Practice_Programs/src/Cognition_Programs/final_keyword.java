package Cognition_Programs;
public class final_keyword{
    final int x = 10;
    final double PI = 3.14;

    public static void main(String[] args){
        final_keyword myObj = new final_keyword();
        //myObj.x = 50;
        //myObj.PI = 25;
        System.out.println(myObj.x);
        System.out.println(myObj.PI);
    }
}