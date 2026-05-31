package com.springcore;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext; // ✅ Correct import

public class App {
	
    public static void main(String[] args) {
        // Load Spring configuration from config.xml
        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");

        // Retrieve the bean named "student" from the context
        Student student1 = (Student) context.getBean("student");

        // Retrieve the bean named "student1" from the context
        Student student2 = (Student) context.getBean("student1");

        // Print the student details
        System.out.println(student1);
        System.out.println(student2);
    }
}