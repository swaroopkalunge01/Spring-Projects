package manytomany;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class mappingdemo {
	public static void main(String[] args) 
	{
		 Configuration cfg=new Configuration();
	        cfg.configure("hibernate.cfg.xml");
	        SessionFactory factory=cfg.buildSessionFactory();
	Emp e1=new Emp();
	Emp e2=new Emp();
	e1.setEid(32);
	e1.setName("Ram1");
	e2.setEid(33);
	e2.setName("Karan1");
	project p1=new project();
	project p2=new project();
	p1.setPid(1);
	p1.setProjectname("Library management1");
	p2.setPid(2);
	p2.setProjectname("CHATBOT1");
	List<Emp>list1=new ArrayList<Emp>();
	List<project>list2=new ArrayList<project>();
	list1.add(e1);
	list1.add(e2);
	list2.add(p1);
	list2.add(p2);
	e1.setProjects(list2);
	p2.setEmps(list1);
	Session s=factory.openSession();
	Transaction tx=s.beginTransaction();
	s.save(e1);
	s.save(e2);
	s.save(p1);
	s.save(p2);
	tx.commit();
	s.close();
}
}