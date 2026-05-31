package Cognition_Programs;
class Parent {
    int num = 10;
    Parent() {
        System.out.println("Parent constructor");
    }
    void display() {
        System.out.println("Parent display: " + num);
    }
}

class Child extends Parent {
    int num = 20;
    Child() {
        super(); // Calls the parent class constructor
        System.out.println("Child constructor");
    }
    void display() {
        super.display(); // Calls the parent class display method
        System.out.println("Child display: " + num);
    }
    void printNum() {
        System.out.println("Parent num: " + super.num); // Accesses the parent class num variable
        System.out.println("Child num: " + num);
    }
}

public class Main {
    public static void main(String[] args) {
        Child child = new Child();
        child.display();
        child.printNum();
    }
}