package Arrays;

public class singleDimensionArrays {

	public static void main(String[] args) {
		//approach 1
		/*	int a[]=new int[5];
			a[0]=100;
			a[1]=200;
			a[3]=300;
			a[4]=400;
			
			System.out.println(a[1]);*/
			
			//Approach 2
			
			/* int a[]= {100,200,300,400};
			System.out.println(a[1]); */
			
			//normal for loop
			/*int a[]= {100,200,300,400};
			for(int i=0;i<a.length;i++)
			{
				System.out.println(a[i]);
			}*/
			
			//enhanced for loop/for each loop
			
			int a[]= {100,200,300,400};
			for(int i:a)// a=100,a=200,a=300,a=400
			{
				System.out.println(i); //100,200,300,400
			}
				
			
			
		}
	  

	

}
