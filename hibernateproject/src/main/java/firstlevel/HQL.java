package firstlevel;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.Hibernate.hibernateproject.Student;

public class HQL {
	public static void main(String[] args){
	Configuration cfg=new Configuration();
       cfg.configure("hibernate.cfg.xml");
       SessionFactory factory=cfg.buildSessionFactory();
	   Session s=factory.openSession();
	   String query="from Student";
	   Query q=s.createQuery(query);
	   //single-(Unique)
	   //multiple-list
	   List<Student>list=q.list();
	   for(Student student:list){
		   System.out.println(student.getName()+" : "+student.getCity());
	   }
	//  s.save(list);
	   s.close();
	   factory.close();
	}
}