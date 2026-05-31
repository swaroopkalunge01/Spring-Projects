package com.Hibernate.hibernateproject;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    @SuppressWarnings("deprecation")
    public static void main(String[] args) {
        System.out.println("Hello World!");

        // Load Hibernate configuration
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        // Build SessionFactory
        SessionFactory factory = cfg.buildSessionFactory();
        System.out.println(factory);

        // Create Student object
        Student st = new Student();
        st.setId(105);
        st.setName("gopal");
        st.setCity("thane");
        System.out.println(st);

        // Open session
        Session session = factory.openSession();

        // Fetch existing student with id = 102
        Student stud = session.get(Student.class, 102);
        System.out.println(stud);

        // Begin transaction
        Transaction tx = session.beginTransaction();

        // Save new student
        session.save(st);

        // Commit transaction
        tx.commit();

        // Close session and factory
        session.close();
        factory.close();
    }
}
