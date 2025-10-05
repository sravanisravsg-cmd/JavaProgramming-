package WaysOfStoringTheDataIntoVariables;

public class StoreDataUsingObjectRefernceVariable {
	
	int stuId;
	String StuName;
	char stuGrad;
    
	void print()
	{
		System.out.println(stuId + " " + StuName +" " + stuGrad);
	}
	
	//storing data using object
	public static void main(String[] args) {
		StoreDataUsingObjectRefernceVariable student=new StoreDataUsingObjectRefernceVariable();
		student.stuId=12345;
		student.StuName="Vignan";
		student.stuGrad='A';
		student.print();
		

	}

}
