package practice_Excel;

import java.util.Random;

public class GenerateRandomNumberTest {

	public static void main(String[] args) 
	{
		Random randomobj = new Random();
		int randomint = randomobj.nextInt(1000);
		System.out.println(randomint);
		

	}

}
