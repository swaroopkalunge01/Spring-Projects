package Java_Kunal.simpleprograms;

import java.awt.List;
import java.util.ArrayList;
import java.util.ListIterator;

public class List_Iterator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
ArrayList l=new ArrayList();
l.add(10);
l.add(200);
l.add(300);
l.add(400);
//l.add(400);
//l.add(null);
l.add(null);
l.add(500);
l.add(null);
System.out.println(l);
ListIterator itr=l.listIterator();
while(itr.hasNext())
{
	System.out.println(itr.next());
}
while(itr.hasPrevious())
{
System.out.println(itr.previous());

}

}
}