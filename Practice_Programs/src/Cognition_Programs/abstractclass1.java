package Cognition_Programs;
abstract class main1{
    public String fname = "John";
    public int age = 24;

    public abstract void study();
}
class Student extends main1{
    public int graduation_year = 2018;
    
    public void study(){
        System.out.println("Studying all day long");
    }
}
public class abstractclass1{
    public static void main(String[] args){
        Student myObj = new Student();
        
        System.out.println("Name: " + myObj.fname);
        System.out.println("Age: " + myObj.age);
        System.out.println("Graduation Year: " + myObj.graduation_year);
        myObj.study();
    }
}