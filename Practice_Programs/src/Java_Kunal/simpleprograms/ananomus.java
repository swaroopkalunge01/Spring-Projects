package Java_Kunal.simpleprograms;
class polygon{
	public void display(){
		System.out.println("Inside the polygon class");
	}
}
class Anonymousdemo{
	public void createclass(){
		//create of ananymus class extending class polygon
		polygon p1=new polygon(){
			public void display(){
				System.out.println("Inside an anonymus class");
			}
				};
				p1.display();
	}
}
public class ananomus {
	public static void main(String[] args) {
		Anonymousdemo an = new Anonymousdemo();
		an.createclass();
		polygon p = new polygon();
		p.display();
	}
}