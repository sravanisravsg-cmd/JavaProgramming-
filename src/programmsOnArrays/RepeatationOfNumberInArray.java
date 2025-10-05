package programmsOnArrays;

import java.util.Scanner;

public class RepeatationOfNumberInArray {

	public static void main(String[] args) {
		int a[]= {1,2,3,1,4,1,6};
		//int num=1;hard coded
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number:");
	int num=sc.nextInt();
	System.out.println("Given number is:"+ num);
		int count=0;
		//for(int i=0;i<a.length;i++)
		for(int i:a)
		{
			if(i==num)
			{
				count+=1;
			}
			
		}
		System.out.println("duplicate count is:" + count);
	}

}
