package com.Stereotype;

import org.springframework.stereotype.Component;
@Component("firststudent")
public class Student 
{
	public void study() {
		System.out.println("student is reading  book");
	}
	 @Override
	    public String toString() {
		 return "Student Component [Bean name: firststudent]";
	    }
} 