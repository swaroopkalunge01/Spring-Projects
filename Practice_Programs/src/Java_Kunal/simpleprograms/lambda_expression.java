package Java_Kunal.simpleprograms;

interface StringReverse {
	String reverse(String s);
}

public class lambda_expression {
	public static void main(String[] args) {

		StringReverse sr = (s) -> {
			StringBuffer sb = new StringBuffer(s);
			return new String(sb.reverse());
		};
		System.out.println(sr.reverse("Kunal"));
	}
}