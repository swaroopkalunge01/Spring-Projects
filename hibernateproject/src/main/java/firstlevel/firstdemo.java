package firstlevel;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import com.Hibernate.hibernateproject.Student;

public class firstdemo {
	public static void main(String[] args)
	{
SessionFactory factory=new Configuration().configure().buildSessionFactory();
Session session=factory.openSession();
//by default enabled
//Caching is a mechanism to enhance the performance a application
//Cache is use to reduce the number of database queries
//First level caching Session Object By default Provide
//Second level Session Factory Manually Enable
Student stud=session.get(Student.class,101);
System.out.println(stud);
System.out.println("working something..");
Student student1=session.get(Student.class,103);
System.out.println(student1);
System.out.println(session.contains(student1));
session.close();
	}
}