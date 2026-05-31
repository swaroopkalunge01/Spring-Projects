package com.springlifecycle;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
        // Load Spring configuration file
        AbstractApplicationContext context = new ClassPathXmlApplicationContext("conf.xml");

        // Register shutdown hook to call destroy methods
        context.registerShutdownHook();

         //Optionally retrieve and use beans
         Samosa s1 = (Samosa) context.getBean("s1");
         System.out.println(s1);

         Pepsi p1 = (Pepsi) context.getBean("p1");
         System.out.println(p1);

        Example example = (Example) context.getBean("example");
        System.out.println(example);
    }
}
