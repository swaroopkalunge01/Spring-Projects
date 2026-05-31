package Java_Kunal.simpleprograms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ListIterator;

public class HashMap_Traverse {

		public static void main(String[] args) {

			ArrayList<String>arr=new ArrayList<String>();

			arr.add("Ankit");

			arr.add("Venna");

			arr.add("Pinkey");

			System.out.println(arr);

			

			for(String str:arr)

			{

				System.out.print(str +"\t"+ str.length() +"\t");

				StringBuffer br=new StringBuffer(str);

				System.out.println(br.reverse());

			}



			//Iterator through Forward

			

			Iterator<String>itr=arr.iterator();

			while(itr.hasNext())

			{

				String next=itr.next();

				System.out.println(next);

			}

			ListIterator<String> litr=arr.listIterator(arr.size());

			while(litr.hasPrevious())

			{

				String pre=litr.previous();

				System.out.println(pre);

			}

		

		//for each

			arr.forEach(e->

			{System.out.println(e);

		

		});

			//Hashmap

			HashMap<String,Integer>cource=new HashMap<>();

			cource.put("java", 1000);

			cource.put("python", 2000);

			System.out.println(cource);

			

			cource.forEach((e1,e2)->{

				System.out.println(e1+"=>"+e2);

			

			});

	}}