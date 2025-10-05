package Oops;

public class EmployeeData {

	//variables
	int empId;
	String empName;
	int empSal;
	String empDes;
	
	//method
	//1.No Parameter, No return value
	/*void m1()
	{
		System.out.println(empId);
		System.out.println(empName);
		System.out.println(empSal);
		System.out.println(empDes);
		} */
	
	//2.No Parameter, return value
	int m2()
	{
		return (empId);
	}
	
	//3.Takes Parameter, No return value
	void m3(String name)
	{
		System.out.println("Hello.." +name);
	}
	
	//4.Takes parameter, returns value
	int m4(int empId)
	{
		return(empId);
	}
	public static void main(String[] args) {
 
		EmployeeData emp1=new EmployeeData();
		emp1.empId=1;
		emp1.empName="Ravi";
		emp1.empSal=3000;
		emp1.empDes="Analyst";
		//emp1.m1();
		//int id=emp1.m2();
		//System.out.println(id)
		//emp1.m3("sravani");
		int id=emp1.m4(12345988);
		System.out.println(id);

	}

}
