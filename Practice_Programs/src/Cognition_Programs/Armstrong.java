package Cognition_Programs;
public class Armstrong{
    public static void main(String[] args){
        int number = 153, OriginalNumber, r, result = 0;
        OriginalNumber = number;

        while(OriginalNumber !=0){
            r = OriginalNumber % 10;
            result = (r*r*r)+ result;
            OriginalNumber /= 10;
        }
        if(result == number){
            System.out.println("Number Is Palindrome");
        }
        else{
            System.out.println("Number Is Not Palindrome");
        }
    }
}