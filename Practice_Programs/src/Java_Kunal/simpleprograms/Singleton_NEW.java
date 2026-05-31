package Java_Kunal.simpleprograms;


//java prgram implementing singleton class
//with method name at tha t class


//class 1
//helper class

public class Singleton_NEW {
     
	
	//static variable single_inheritance of type singleton
	private static Singleton_NEW single_instance = null;
	
	
	//declaring a variable of type string
	public String s;
	
	//constructor of the class
	
	//constructor of this class
	//here privtae constructor is used
	//restricted to this class itself
	private Singleton_NEW()
	{
		s = "Hello I am a string part of Singleton class";
	}
	
	//method
	//static methos to create instance of the singleton class
	
	public static Singleton_NEW Singleton_NEW()
	{
		//to ensure only one instance is created
		if (single_instance == null) 
		{
			single_instance = new Singleton_NEW();
		}
		return single_instance;
	}
}

//class 2
//Main class	

class Singletonclass {
	//main driver class

	public static void main(String[] args) {
		{
			//instantitating singleton class with variable x
		  Singleton_NEW x = Singleton_NEW.Singleton_NEW();
		  
		//instantitating singleton class with variable y
		  Singleton_NEW y = Singleton_NEW.Singleton_NEW();
		  
		//instantitating singleton class with variable z
		  Singleton_NEW z = Singleton_NEW.Singleton_NEW();
		  
		  
		  //now changing variable of instance x
		  //via toUppeeCase() Method
		  x.s = (x.s).toUpperCase();
		  
		  
		  //print display commands
		  System.out.println("String from x is "+ x.s);
		  System.out.println("String from y is "+ y.s);
		  System.out.println("String from z is "+ z.s);
		  
		  //now again changing the varuable of instance z
		  z.s =(z.s).toLowerCase();
		  
		  System.out.println("String from x is "+ x.s);
		  System.out.println("String from y is "+ y.s);
		  System.out.println("String from z is "+ z.s);
		}
	}
}


