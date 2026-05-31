package Cognition_Programs;
public class Book {
    private String name;
    private String author_name;
    private double pricing;

    public Book() {
        this.name = "Unknown";
        this.author_name = "Unknown";
        this.pricing = 0.0;
    }
    public Book(String name, String author_name) {
        this.name = name;
        this.author_name = author_name;
        this.pricing = 0.0;
    }
    public Book(String name, String author_name, double pricing) {
        this.name = name;
        this.author_name = author_name;
        this.pricing = pricing;
    }
    public static void main(String[] args) {
        Book book1 = new Book();
        System.out.println("Book1 Title: " + book1.name);
        System.out.println("Book1 Author: " + book1.author_name);
        System.out.println("Book1 Price: " + book1.pricing);

        Book book2 = new Book("Amatka", "Karin Tidbeck");
        System.out.println("Book2 Title: " + book2.name);
        System.out.println("Book2 Author: " + book2.author_name);
        System.out.println("Book2 Price: " + book2.pricing);

        Book book3 = new Book("Altered Carbon", "Richard K. Morgan", 18.99);
        System.out.println("Book3 Title: " + book3.name);
        System.out.println("Book3 Author: " + book3.author_name);
        System.out.println("Book3 Price: " + book3.pricing);
    }
}