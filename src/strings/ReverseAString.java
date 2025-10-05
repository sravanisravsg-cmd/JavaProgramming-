package strings;

public class ReverseAString {

	public static void main(String[] args) {
		String s="MADAM";
		String rev="";
		for(int i=s.length()-1;i>=0;i--)
		{
	   rev=rev+s.charAt(i);
	   
		}
		System.out.println(rev);
		System.out.println(s);
if(s.equals(rev))
{
 System.out.println("Given string is palindrome");
	}else
System.out.println("Given string is not palindrome");
	}

}
