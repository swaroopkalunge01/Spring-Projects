package Java_Kunal.simpleprograms;

import java.util.HashSet;

import java.util.Hashtable;

import java.util.Set;



public class Exception_NoSuchElement {



	public static void main(String[] args) {

		Set exampleSet= new HashSet();

		Hashtable exampleTable=new Hashtable();

		exampleSet.iterator().next(); //accessing set

		exampleTable.elements().nextElement(); //accessing hash table

		// This throws a NoSuchElementException as there are

        // no elements in Set and HashTable and we are

        // trying to access elements

	}

}