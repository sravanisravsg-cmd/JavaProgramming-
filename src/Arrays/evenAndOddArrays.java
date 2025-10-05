package Arrays;

public class evenAndOddArrays {

	public static void main(String[] args) {
		int a[]= {1,2,3,4,5,6,7,8,10};
		int even=0;
		int odd=0;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]%2==0)
			{
				
				even=even+1;
				
			}else if(a[i]%2!=0)
			{
				
				odd=odd+1;
				
			}
			
		}
		System.out.println("even=" + even);
		System.out.println("odd=" + odd);


	}

}
