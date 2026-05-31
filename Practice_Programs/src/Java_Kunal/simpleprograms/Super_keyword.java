package Java_Kunal.simpleprograms;
class Animal1
{
	void eat()
	{
		System.out.println("eating");
	}
}

class dog1 extends Animal1
{
	void eat()
	{
		System.out.println("eating bread");
	}
	void bark()
	{
		System.out.println("barking");
	}
	void work()
	
	{
		
		super.eat();
		bark();
	}
}
public class Super_keyword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
dog1 d=new dog1();
d.work();
	}

}
