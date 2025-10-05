package ThisAndStaticKeywords;

public class StaticKeyword {
    
	static int a=10; //static keyword
	String name="sravani"; //non-static keyword
	
	
   void m1() //non-static method
	{
		System.out.println(a);
	}
	
	 static void m2() //static method
	{
			System.out.println("name is:" + a);

	}
	 
	 void m() //non-static method
	 {
			System.out.println(a); //static variable
			System.out.println(name); //non-static
			m2();  //static method
			m1();  //non-static method
 
	 }
	 
	public static void main(String[] args) {
     // System.out.println(a);
     // m2(); // static method so accessed without object
      StaticKeyword st=new StaticKeyword();
      //st.m1(); //non-static method so accessed through object
      st.m(); //accessing non-static method
	}

}
