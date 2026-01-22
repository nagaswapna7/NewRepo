package practice_Excel;

public class AlphanumericRandomNumberTest {

	public static void main(String[] args)
	{
		int n=15;
		
		//Choose a character random from this string
		String alphanumericString="ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789abcdefghijklmnopqrstuvwxyz";
		
		//Create a StringBuffer size of alphanumeric string
		StringBuilder sb = new StringBuilder(n);
		
		for (int i = 0; i < n; i++) 
		{
			//Generate a random number between 0 to alphanumericString variable length
			int index= (int) (alphanumericString.length()*Math.random());
			
			//Add character one by one in teh end of sb
			sb.append(alphanumericString.charAt(index));
		}
		System.out.println(sb);

	}

}
