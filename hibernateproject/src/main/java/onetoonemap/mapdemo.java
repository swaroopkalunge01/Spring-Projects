package onetoonemap;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class mapdemo {
	@SuppressWarnings("deprecation")
	public static void main(String[] args) 
	{
		System.out.println( "Hello World!" );
        Configuration cfg=new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory factory=cfg.buildSessionFactory();
	//creating question
        Question q1=new Question();
	q1.setQuestionId(1214);
	q1.setQuestion("What is java");
	//creating answer
	Answer answer=new Answer();
	answer.setAnswerId(347);
	answer.setAnswer("Java is programming language");
	answer.setQuestion(q1);
	q1.setAnswer(answer);
	//creating question
    Question q2=new Question();
q2.setQuestionId(242);
q2.setQuestion("What is collection Framework");
//creating answer
Answer answer1=new Answer();
answer1.setAnswerId(344);
answer1.setAnswer("API to work with objects in java");
answer1.setQuestion(q2);
q2.setAnswer(answer1);
	//session
	Session s=factory.openSession();
	Transaction tx=s.beginTransaction();
	//save
	s.save(q1);
	s.save(q2);
	s.save(answer1);
	s.save(answer);
	tx.commit();
	s.close();
	factory.close();
	}
}