package WaysOfStoringTheDataIntoVariables;

public class StoredataUsingConstructor {
	
	      int stuId;
		  String StuName;
	   	char stuGrad;
	   	
	    //storing data using constructor
	   	StoredataUsingConstructor(int id, String Name, char Grad)
		{
			stuId=id;
			StuName=Name;
			stuGrad=Grad;
		}
	   	
	   	void print()
	   	{
			System.out.println(stuId + " " + StuName +" " + stuGrad);
	   	}
	   	
	public static void main(String[] args) {
		StoredataUsingConstructor student=new StoredataUsingConstructor(12345,"Sravani",'A');
		student.print();
		
	}

}
