package onetomanymap;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
public class demomap {
	@SuppressWarnings("deprecation")
	public static void main(String[] args) 
	{
		System.out.println( "Hello World!" );
        Configuration cfg=new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory factory=cfg.buildSessionFactory();
	//creating question
        Question1 q1=new Question1();
	q1.setQuestionId(1);
	q1.setQuestion("What is java");
	//creating answer
	Answer1 answer=new Answer1();
	answer.setAnswerId(30);
	answer.setAnswer("Java is programming language");
	answer.setQuestion(q1);
	Answer1 answer1=new Answer1();
	answer1.setAnswerId(301);
	answer1.setAnswer("with the help of java we can create software");
	answer1.setQuestion(q1);
	Answer1 answer2=new Answer1();
	answer2.setAnswerId(31);
	answer2.setAnswer("java has different type of framework");
	answer2.setQuestion(q1);
	List<Answer1>list=new ArrayList<Answer1>();
	list.add(answer);
	list.add(answer1);
	list.add(answer2);
	q1.setAnswers(list);
	//session
	Session s=factory.openSession();
	Transaction tx=s.beginTransaction();
	//save
	s.save(q1);
	s.save(answer);
	s.save(answer1);
	s.save(answer2);
	tx.commit();
	//fetching
	/*Question newQ=(Question)s.get(Question.class,242);
	System.out.println(newQ.getQuestion());
	System.out.println(newQ.getAnswer().getAnswer());*/
	s.close();
	factory.close();
	}
	}