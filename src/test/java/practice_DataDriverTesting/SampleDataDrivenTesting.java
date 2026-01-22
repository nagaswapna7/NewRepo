package practice_DataDriverTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class SampleDataDrivenTesting {

	public static void main(String[] args) throws IOException
	{
		FileInputStream fis = new FileInputStream("C:\\Users\\venka\\OneDrive\\Desktop\\commondata.properties");

		Properties propobj = new Properties();
		
		propobj.load(fis);
		
		String browserName = propobj.getProperty("browser");
		
		System.out.println(browserName);
		
		String urlName = propobj.getProperty("url");
		System.out.println(urlName);
	}

}
