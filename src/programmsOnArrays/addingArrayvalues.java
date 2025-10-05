package programmsOnArrays;

public class addingArrayvalues {

	public static void main(String[] args) {
		
     int a[]= {5,10,15,20,25};
     int res=0;
     for(int i=0;i<a.length;i++)
     {
    	 int b=a[i];	
    	  res=b+res;
     }
	  System.out.println(res);
	}

}
