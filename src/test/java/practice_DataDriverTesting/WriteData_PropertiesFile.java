package practice_DataDriverTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class WriteData_PropertiesFile {

	public static void main(String[] args) throws IOException 
	{
		FileInputStream fis = new FileInputStream("./Data/Properties_File/dws_writedata.properties");
		
		Properties propobj = new Properties();
		
		propobj.load(fis);
		
		propobj.put("browser", "chrome");
		propobj.put("url", "https://demowebshop.tricentis.com/");
		propobj.put("email", "nagaswapna2001@gmail.com");
		propobj.put("password", "Swapnan7@");
		
		FileOutputStream fos = new FileOutputStream("./Data/Properties_File/dws_writedata.properties");
		
		propobj.store(fos, "Data updated");
		
		System.out.println("done");
	}

}
