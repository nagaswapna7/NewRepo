package practice.orgtest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class VerifydropdownTest 
{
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
		String position = book.getSheet("Register").getRow(1).getCell(5).getStringCellValue();
		int displaynum = (int) book.getSheet("Register").getRow(1).getCell(6).getNumericCellValue();
		String display = String.valueOf(displaynum);
		
		
		WebDriver driver = null;
		
		if(browser.equals("chrome"))
		{
			driver = new ChromeDriver();
		}
		else if (browser.equals("edge"))
		{
			driver = new EdgeDriver();
		}
		else if (browser.equals("firefox")) 
		{
			driver = new FirefoxDriver();
		}
		
			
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
			
			String account = driver.findElement(By.xpath("(//a[@class='account'])[1]")).getText();
			if(account.contains(email1))
			{
				System.out.println(email1 + " is created ==> pass");
			}
			else
			{
				System.out.println(email1 + " is not created ==> fail");
			}
			
			//driver.findElement(By.xpath("(//a[@class='account'])[1]")).click();
			
			String accountname = driver.findElement(By.xpath("(//a[@class='account'])[1]")).getText();
			
			if(accountname.equals(email1))
			{
				System.out.println(email1+"information is created ==> pass");
			}
			else 
			{
				System.out.println(email1+"information is not created ==> fail");
			}
			
			
			driver.findElement(By.xpath("(//a[contains(text(),'Books')])[1]")).click();
			
			WebElement positionele = driver.findElement(By.id("products-orderby"));
			Select selobj = new Select(positionele);
			selobj.selectByVisibleText(position);
			
			String positionvalue = driver.findElement(By.xpath("//option[@value='https://demowebshop.tricentis.com/books?orderby=15']")).getText();
			System.out.println(positionvalue);
			if(positionvalue.equals(position))
			{
				System.out.println(position +" information is verified ==> pass");
			}
			else
			{
				System.out.println(position +" information is not verified ==> fail");
			}
			
			
			WebElement displayele = driver.findElement(By.id("products-pagesize"));
			Select selobj1 = new Select(displayele);
			selobj1.selectByVisibleText(display);

			// Refresh happens --> locate again
			displayele = driver.findElement(By.id("products-pagesize"));
			Select selobj2 = new Select(displayele);
			String selectedDisplay = selobj2.getFirstSelectedOption().getText();

			if(selectedDisplay.equals(display))
			{
			    System.out.println(display + " information is verified ==> PASS");
			}
			else
			{
			    System.out.println(display + " information is NOT verified ==> FAIL");
			}

			
			
			driver.findElement(By.linkText("Log out")).click();
			System.out.println("done");
			
			
			driver.quit();
			
			
	}
}
