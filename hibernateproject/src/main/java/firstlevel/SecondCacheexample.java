package firstlevel;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.Hibernate.hibernateproject.Student;

public class SecondCacheexample {
	public static void main(String[] args)
	{
		SessionFactory factory=new Configuration().configure().buildSessionFactory();
		Session session1=factory.openSession();
		//by default enabled
		Student stud=session1.get(Student.class,101);
		System.out.println(stud);
		session1.close();
		Session session2=factory.openSession();
		Student stud2=session2.get(Student.class,103);
		System.out.println(stud2);
	session2.close();
	}
}