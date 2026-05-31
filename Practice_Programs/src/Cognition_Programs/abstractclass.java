package Cognition_Programs;
abstract class main{
    public java.lang.String fname = "John";
    public int age = 24;
    public abstract void study();
}
class student extends main{
    public int graduation_year = 2018;
    
    public void study(){
        System.out.println("Studying all day long");
    }
}
class abstractclass{
    public static void main(String[] args){
        student myObj = new student();
        System.out.println("Name: " + myObj.fname);
        System.out.println("Age: " + myObj.age);
        System.out.println("Graduation Year: " + myObj.graduation_year);
        myObj.study();
    }
}