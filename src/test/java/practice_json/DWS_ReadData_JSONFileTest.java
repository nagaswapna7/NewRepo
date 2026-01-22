package practice_json;

import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class DWS_ReadData_JSONFileTest
{
	@Test
	public void jsonFile() throws EncryptedDocumentException, IOException, ParseException
	{
		//Read the data from Json file
		JSONParser parserobj = new JSONParser();
		Object obj1 = parserobj.parse(new FileReader("./Data/Json_file/AppCommonData.json"));
		JSONObject obj = (JSONObject) obj1;
		
		String browser = (String) obj.get("browser");
		String url = (String) obj.get("url");
		String email = (String) obj.get("username"); 
		String password = (String) obj.get("password");
		
		//Generate a random number
		Random randomobj = new Random();
		int randomint = randomobj.nextInt(1000);
		
		//Read test script data from excel
		FileInputStream fis1 = new FileInputStream("./Data/Excel_File/DWS_TestScriptData.xlsx");
		Workbook book = WorkbookFactory.create(fis1);
		String firstName=book.getSheet("Register").getRow(1).getCell(0).toString();
		String lastName=book.getSheet("Register").getRow(1).getCell(1).toString();
		String email1=randomint+book.getSheet("Register").getRow(1).getCell(2).toString();
		String password1=book.getSheet("Register").getRow(1).getCell(3).toString();
		String confirmPassword=book.getSheet("Register").getRow(1).getCell(4).toString();
		
		
		WebDriver driver=null;
		
		if(browser.equals("chrome"))
		{
			driver = new ChromeDriver();
		}
		else if(browser.equals("edge"))
		{
			driver = new EdgeDriver();
		}
		else if(browser.equals("firefox"))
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
		driver.findElement(By.linkText("Log out")).click();
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys(email);
		driver.findElement(By.id("Password")).sendKeys(password);
		driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
		driver.findElement(By.linkText("Log out")).click();
		driver.quit();
	}
}
