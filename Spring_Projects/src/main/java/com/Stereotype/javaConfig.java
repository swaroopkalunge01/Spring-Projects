package com.Stereotype;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages="com.Stereotype")
public class javaConfig 
{
	@Bean
	public Student getStudent()
	{
		Student stud=new Student();
		return stud;
	}
}