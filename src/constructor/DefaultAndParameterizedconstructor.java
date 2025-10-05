package constructor;

public class DefaultAndParameterizedconstructor {

	int a,b;
	
	//default constructor
	DefaultAndParameterizedconstructor()
	{
		a=100;
		b=200;
	}
	
	//parameterized constructor
	DefaultAndParameterizedconstructor(int x,int y)
	{
	 	a=x;
	 	b=y;
	}
	void sum()
	{
		System.out.println(a+b);
	}
	
	public static void main(String[] args) {
	//	DefaultAndParameterizedconstructor c=new DefaultAndParameterizedconstructor(); //invoke default constructor
		DefaultAndParameterizedconstructor c=new DefaultAndParameterizedconstructor(100,100); //parameterized constructor
		c.sum();
	}

}
