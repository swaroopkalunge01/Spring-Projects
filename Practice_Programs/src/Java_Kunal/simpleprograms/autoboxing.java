package Java_Kunal.simpleprograms;

public class autoboxing {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 20;
		Integer i = Integer.valueOf(a); // converting int into integer explicitly
		Integer j = a; // autoboxing, now compiler will write Integer.vlaueOf(a) internally

		System.out.println(a + "  " + i + "  " + j);
	}
}
//autoboxing is the feature of java that allows automatic conversion of primirtive data types into object