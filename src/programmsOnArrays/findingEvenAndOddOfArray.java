package programmsOnArrays;

public class findingEvenAndOddOfArray {

	public static void main(String[] args) {

		int a[]= {1,2,3,4,5,6,7,8};
		
		int Evencount=0; //0+1
		int OddCount=0; //1
		for(int i=0;i<a.length;i++)
		{
			int value=a[i]; // 1,2,3
			if(value%2==0) // 1/2==0,2/2==0
			{
				Evencount=Evencount+1; //1
			}
			else {
				OddCount=OddCount+1; //1
			}
			
		}
        System.out.println(Evencount+ " " +OddCount);

	}

}
