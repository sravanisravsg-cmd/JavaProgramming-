package programmsOnArrays;

public class FindLargestNumberInArray {

	public static void main(String[] args) {
		int a[]= {10,30,40,60,20};
		int largest=a[0]; // 10
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>largest) //10>10, 30>10,40>30, 40>60, 
			{
				largest=a[i]; //largest =30, largest=40,
			}
		}
System.out.println(largest);
	}

}

