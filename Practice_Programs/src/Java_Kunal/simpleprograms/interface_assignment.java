package Java_Kunal.simpleprograms;

interface Printable8{  
void print();  

}  
interface Showable8 extends Printable8{  

void show();  

}  

class interfaceclass implements Showable8
{  
public void print()
{
	System.out.println("Hello");
}  

public void show()
{
	System.out.println("Welcome");
	}  
public static void main(String args[]){  



	interfaceclass obj = new interfaceclass();  
obj.print();  
obj.show();  

 }  

}   
