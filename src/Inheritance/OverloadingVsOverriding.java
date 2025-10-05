package Inheritance;

class parent
{
	void m1(int a)
	{
		System.out.println(a);
	}
	void m2(int b)
	{
		System.out.println(b);

	}
}

class child extends parent 
{
	void m1(int a)  //overriding
	{
		System.out.println(a*a);

	}
	void m2(int a, int b) //overloading
	{
		System.out.println(a+b);

	}
}
public class OverloadingVsOverriding {
	
	

	public static void main(String[] args) {
		child ch=new child();
		ch.m1(10);
		ch.m2(10, 20);
		ch.m2(10);
	}

}
