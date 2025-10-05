package programmsOnArrays;

import java.util.Scanner;

public class TakingInputFromKeyboard {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		//int num=sc.nextInt(); //for numbers
		//double num=sc.nextDouble();//for decimal numbers
		String s=sc.next(); //for string
		System.out.println("Given number is:" + s);

	}


}
