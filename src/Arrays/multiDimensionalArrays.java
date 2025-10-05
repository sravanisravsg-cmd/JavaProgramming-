package Arrays;

public class multiDimensionalArrays {

	public static void main(String[] args) {
		//Decalaration
		
		/*int a[][]=new int[3][2];
		
		//adding values
		
		a[0][0]=100;
		a[0][1]=200;
		
		a[1][0]=300;
		a[1][1]=400;
		
		a[2][0]=500;
		a[2][1]=600;
		
		System.out.println(a[1][1]);*/
		
		//Approach 2
		int a[][]= {{100,200},{300,400},{500,600}};
		System.out.println(a.length); 
		
		//normal for loop
		
		/* for(int r=0;r<a.length;r++)
		{
			for(int c=0;c<a[r].length;c++)
			{
			System.out.print(a[r][c] + " ");	
			}
			System.out.println();	
		} */
		
		//enhanced for loop
		for(int arr[]:a) //a[]=0
		{
			for(int x:arr) //0,0 0,1
				{
				System.out.println(x);
			}
		}

	}

}
