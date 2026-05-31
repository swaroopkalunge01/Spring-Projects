package Java_Kunal.simpleprograms;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class bufferreader {
	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		InputStreamReader r = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader(r);
		System.out.println("Enter your Name");
		String name = br.readLine();
		System.out.println("Your Name Is : " + name);
	}
}