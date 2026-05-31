package com.springcore.collection;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	public static void main(String[] args) 
	{
        ClassPathXmlApplicationContext context= new ClassPathXmlApplicationContext("collectionconfig.xml");

        Emp emp4=(Emp)context.getBean("emp4");

        System.out.println(emp4.getName());
        System.out.println(emp4.getPhones());
        System.out.println(emp4.getAddress());
        System.out.println(emp4.getCourses());
	}
}