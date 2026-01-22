package practice_DataDriverTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class ReadData_PropertiesFile {

	public static void main(String[] args) throws IOException 
	{
		WebDriver driver;
		
		FileInputStream fis = new FileInputStream("./Data/Properties_File/dws_readdata.properties");
		
		Properties propobj = new Properties();
		
		propobj.load(fis);
		
		String browser = propobj.getProperty("browser");
		
		if(browser.equals("chrome"))
		{
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get(propobj.getProperty("url"));
			driver.findElement(By.xpath("//a[text()='Log in']")).click();
			driver.findElement(By.id("Email")).sendKeys(propobj.getProperty("email"));
			driver.findElement(By.id("Password")).sendKeys(propobj.getProperty("password"));
			driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
			driver.close();
			System.out.println("chrome-done");
		}
		else if(browser.equals("edge"))
		{
			driver = new EdgeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get(propobj.getProperty("url"));
			driver.findElement(By.xpath("//a[text()='Log in']")).click();
			driver.findElement(By.id("Email")).sendKeys(propobj.getProperty("email"));
			driver.findElement(By.id("Password")).sendKeys(propobj.getProperty("password"));
			driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
			driver.close();
			System.out.println("edge-done");
		}
		else if(browser.equals("firefox"))
		{
			driver = new FirefoxDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get(propobj.getProperty("url"));
			driver.findElement(By.xpath("//a[text()='Log in']")).click();
			driver.findElement(By.id("Email")).sendKeys(propobj.getProperty("email"));
			driver.findElement(By.id("Password")).sendKeys(propobj.getProperty("password"));
			driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
			driver.close();
			System.out.println("firefox-done");
		}
	}

}
