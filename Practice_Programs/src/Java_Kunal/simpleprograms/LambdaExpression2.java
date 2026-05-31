package Java_Kunal.simpleprograms;

public class LambdaExpression2 {

	public static void main(String[] args)
	{
		interface Drawable
		{
			
			public String draw();

		}
				Drawable d=()->{
					return "I have nothing to say";
				};
				System.out.println(d.draw());
						}
	}


