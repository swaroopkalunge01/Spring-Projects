package Cognition_Programs;
class Parent_A {
    int num = 10;

    Parent_A() {
        System.out.println("Parent constructor");
    }

    void display() {
        System.out.println("Parent display: " + num);
    }
}

class Child_A extends Parent_A {
    int num = 20;

    Child_A() {
        super(); // Calls the parent class constructor
        System.out.println("Child constructor");
    }

    @Override
    void display() {
        super.display(); // Calls the parent class display method
        System.out.println("Child display: " + num);
    }

    void printNum() {
        System.out.println("Parent num: " + super.num); // Access parent variable
        System.out.println("Child num: " + num);
    }
}

public class parent {
    public static void main(String[] args) {
        Child_A child = new Child_A();
        child.display();
        child.printNum();
    }
}