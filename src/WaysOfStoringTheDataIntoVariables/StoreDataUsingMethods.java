package WaysOfStoringTheDataIntoVariables;

public class StoreDataUsingMethods {

	
      int stuId;
	String StuName;
	char stuGrad;
    
	void print(int id, String Name, char Grad)
	{
		stuId=id;
		StuName=Name;
		stuGrad=Grad;
		System.out.println(stuId + " " + StuName +" " + stuGrad);
		//System.out.println(id + " " + Name +" " + Grad);
	}
	
	//storing data using method
	public static void main(String[] args) {
		StoreDataUsingMethods student=new StoreDataUsingMethods();
		student.print(12345, "sravani", 'A');
	}

}
