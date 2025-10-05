package programmsOnArrays;

public class FindSmallestNumberFromArray {

	public static void main(String[] args) {
		int a[]= {10,30,40,60,20,5};
		int smallest=a[0]; // 10
		for(int i=0;i<a.length;i++)
		{
			if(a[i]<smallest) //10>10, 30>10,40>30, 40>60, 
			{
				smallest=a[i]; //largest =30, largest=40,
			}
		}
System.out.println(smallest);
	}


	}


