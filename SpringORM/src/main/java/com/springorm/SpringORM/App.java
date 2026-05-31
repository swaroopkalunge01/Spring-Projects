package com.springorm.SpringORM;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.spring.orm.dao.StudentDao;
import com.spring.orm.entities.Student;

public class App {
    public static void main(String[] args) throws Exception {

        @SuppressWarnings("resource")
		ApplicationContext context = new ClassPathXmlApplicationContext("configorm.xml");
        StudentDao studentDao = context.getBean("studentDao", StudentDao.class);

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        boolean go = true;

        System.out.println("===== Welcome to Student Management App =====");

        while (go) {
            System.out.println("PRESS 1 for add new student");
            System.out.println("PRESS 2 for display all students");
            System.out.println("PRESS 3 for get detail of single student");
            System.out.println("PRESS 4 for delete student");
            System.out.println("PRESS 5 for update student");
            System.out.println("PRESS 6 for exit");

            try {
                int input = Integer.parseInt(br.readLine());

                switch (input) {
                    case 1:
                        System.out.println("Enter user id:");
                        int uId = Integer.parseInt(br.readLine());
                        System.out.println("Enter user name:");
                        String uName = br.readLine();
                        System.out.println("Enter user city:");
                        String uCity = br.readLine();

                        Student s = new Student(uId, uName, uCity);
                        int r = studentDao.insert(s);
                        System.out.println(r + " student added");
                        break;

                    case 2:
                        List<Student> allStudents = studentDao.getAllStudents();
                        for (Student st : allStudents) {
                            System.out.println(st);
                        }
                        break;

                    case 3:
                        System.out.println("Enter user id:");
                        int userId = Integer.parseInt(br.readLine());
                        Student student = studentDao.getStudent(userId);
                        System.out.println(student);
                        break;

                    case 4:
                        System.out.println("Enter user id to delete:");
                        int id = Integer.parseInt(br.readLine());
                        studentDao.deleteStudent(id);
                        System.out.println("Student deleted...");
                        break;

                    case 5:
                        System.out.println("Enter user id to update:");
                        int us = Integer.parseInt(br.readLine());
                        System.out.println("Enter new name : ");
                        String newName = br.readLine();
                        System.out.println("Enter new city : ");
                        String newCity = br.readLine();
                        Student stud = new Student(us, newName, newCity);
                        studentDao.updateStudent(stud);
                        System.out.println("Student updated...");
                        break;

                    case 6:
                        go = false;
                        break;
                }
            } catch (Exception e) {
                System.out.println("Invalid Input! Try again.");
                System.out.println(e.getMessage());
            }
        }
        System.out.println("Thank you for using my application");
    }
}