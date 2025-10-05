package strings;

public class OccurencesOfCharacterInString {

	public static void main(String[] args) {
		String s="abcabcasja";
		char search_element='b';
		int count=0;
		for(int i=0;i<s.length();i++)
		{
			char a=s.charAt(i); //a
		if(a==search_element) //a=a
		{
			count++;
		}
	
		}
 System.out.println(count);
	}

}
