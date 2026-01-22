package practice_Excel;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Integrate_Properties_Excel_DWS {

	public static void main(String[] args) throws IOException
	{
		FileInputStream fis = new FileInputStream("./Data/Properties_File/dws_readdata.properties");
		
		Properties propobj = new Properties();
		
		propobj.load(fis);
		
		String browser=propobj.getProperty("browser");
		String url=propobj.getProperty("url");
		String email=propobj.getProperty("email");
		String password=propobj.getProperty("password");
		
		//Generate the random number
		Random randomobj = new Random();
		int randomint = randomobj.nextInt(1000);
		
		FileInputStream fis1 = new FileInputStream("./Data/Excel_File/DWS_TestScriptData.xlsx");
		Workbook book = WorkbookFactory.create(fis1);
		String firstName=book.getSheet("Register").getRow(1).getCell(0).toString();
		String lastName=book.getSheet("Register").getRow(1).getCell(1).toString();
		String email1=randomint+book.getSheet("Register").getRow(1).getCell(2).toString();
		String password1=book.getSheet("Register").getRow(1).getCell(3).toString();
		String confirmPassword=book.getSheet("Register").getRow(1).getCell(4).toString();
		
		
		WebDriver driver;
		
		if(browser.equals("chrome"))
		{
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get(url);
			driver.findElement(By.xpath("//a[text()='Register']")).click();
			driver.findElement(By.id("gender-female")).click();
			driver.findElement(By.id("FirstName")).sendKeys(firstName);
			driver.findElement(By.id("LastName")).sendKeys(lastName);
			driver.findElement(By.id("Email")).sendKeys(email1);
			driver.findElement(By.id("Password")).sendKeys(password1);
			driver.findElement(By.id("ConfirmPassword")).sendKeys(confirmPassword);
			driver.findElement(By.id("register-button")).click();
			driver.findElement(By.xpath("(//div[@class='buttons']/input[@type='button'])[2]")).click();
			driver.findElement(By.linkText("Log out")).click();
			driver.findElement(By.linkText("Log in")).click();
			driver.findElement(By.id("Email")).sendKeys(email);
			driver.findElement(By.id("Password")).sendKeys(password);
			driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
			driver.findElement(By.linkText("Log out")).click();
			driver.close();
			
			System.out.println("chrome-done");
		}
		else if(browser.equals("edge"))
		{
			driver = new EdgeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get(propobj.getProperty("url"));
			driver.findElement(By.xpath("//a[text()='Register']")).click();
			driver.findElement(By.id("gender-female")).click();
			driver.findElement(By.id("FirstName")).sendKeys(firstName);
			driver.findElement(By.id("LastName")).sendKeys(lastName);
			driver.findElement(By.id("Email")).sendKeys(email1);
			driver.findElement(By.id("Password")).sendKeys(password1);
			driver.findElement(By.id("ConfirmPassword")).sendKeys(confirmPassword);
			driver.findElement(By.id("register-button")).click();
			driver.findElement(By.xpath("(//div[@class='buttons']/input[@type='button'])[2]")).click();
			driver.findElement(By.linkText("Log out")).click();
			driver.findElement(By.linkText("Log in")).click();
			driver.findElement(By.id("Email")).sendKeys(email);
			driver.findElement(By.id("Password")).sendKeys(password);
			driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
			driver.findElement(By.linkText("Log out")).click();
			driver.close();
			
			System.out.println("edge-done");
		}
		else if(browser.equals("firefox"))
		{
			driver = new FirefoxDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get(propobj.getProperty("url"));
			driver.findElement(By.xpath("//a[text()='Register']")).click();
			driver.findElement(By.id("gender-female")).click();
			driver.findElement(By.id("FirstName")).sendKeys(firstName);
			driver.findElement(By.id("LastName")).sendKeys(lastName);
			driver.findElement(By.id("Email")).sendKeys(email1);
			driver.findElement(By.id("Password")).sendKeys(password1);
			driver.findElement(By.id("ConfirmPassword")).sendKeys(confirmPassword);
			driver.findElement(By.id("register-button")).click();
			driver.findElement(By.xpath("(//div[@class='buttons']/input[@type='button'])[2]")).click();
			driver.findElement(By.linkText("Log out")).click();
			driver.findElement(By.linkText("Log in")).click();
			driver.findElement(By.id("Email")).sendKeys(email);
			driver.findElement(By.id("Password")).sendKeys(password);
			driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
			driver.findElement(By.linkText("Log out")).click();
			driver.close();
			
			System.out.println("firefox-done");
		}
		
		

	}

}
