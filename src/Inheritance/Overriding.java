package Inheritance;

class bank
{
	 double roi()
	{
		return 0;
	}
}

class ICICI extends bank
{
	 double roi()
	{
		return 10.2;
	}
}

class SBI extends bank
{
	 double roi()
	{
		return 11.3;
	}
}

public class Overriding {

	public static void main(String[] args) {
		ICICI ic=new ICICI();
		double roi=ic.roi();
		System.out.println(roi);

	}

}

