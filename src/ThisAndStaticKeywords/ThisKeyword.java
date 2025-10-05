package ThisAndStaticKeywords;

public class ThisKeyword {
 int a,b;
 
 void m1(int a, int b)
 {
	 this.a=a; //this.a is class variable and a is local variable/method variable
	 this.b=b;
 }
 
 void m1()
 {
	 System.out.println(a);

 }
	public static void main(String[] args) {
		
		ThisKeyword th=new ThisKeyword();
		th.m1(10,20);
		th.m1();
	}

}
