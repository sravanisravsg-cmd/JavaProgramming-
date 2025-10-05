package Polymorphism;

public class Overloading {
    int a=10,b=20;
    
    //1.method m1 with no params
    void m1()
    {
    	System.out.println(a+b);
    }
    
    //2.method m1 with parameters 
    void m1(int x, int y) 
    {
    	System.out.println(x+y);

    }
    
    //3.method m1 with different data type of parameters
    void m1(int x, double y)
    {
    	System.out.println(x+y);
	
    }
    
    //4.method m1 with different order of parameters
    void m1(double x, int y) 
    {
    	System.out.println(x+y);
	
    }
	public static void main(String[] args) {
      Overloading ld=new Overloading();
      ld.m1(20,30.5);
	}

}
