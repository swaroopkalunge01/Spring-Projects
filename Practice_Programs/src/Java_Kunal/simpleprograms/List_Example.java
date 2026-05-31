package Java_Kunal.simpleprograms;

import java.util.ArrayList;
import java.util.List;

public class List_Example {

	public static void main(String[] args) {
		
  List<String>list=new ArrayList<String>();
  list.add("Mango");
  list.add("Cherry");
  list.add("Apple");
  //iterating the list element using for each loop
  for(String fruit:list)
  {
	  System.out.println(fruit);
  }
  }

}
