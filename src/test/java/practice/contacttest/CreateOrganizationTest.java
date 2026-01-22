package practice.contacttest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CreateOrganizationTest {

	public static void main(String[] args) throws IOException, InterruptedException
	{
		FileInputStream fis = new FileInputStream("./Data/Properties_File/Vtiger_OrganizationData.properties");
		
		Properties propobj = new Properties();
		
		propobj.load(fis);
		
		String browser=propobj.getProperty("browser");
		String url=propobj.getProperty("url");
		String username=propobj.getProperty("username");
		String password=propobj.getProperty("password");
		
		//Generate the random number
		Random randomobj = new Random();
		int randomint = randomobj.nextInt(10000);
		
		FileInputStream fis1 = new FileInputStream("./Data/Excel_File/org_Data.xlsx");
		Workbook book = WorkbookFactory.create(fis1);
		String orgName=book.getSheet("contact").getRow(7).getCell(2).toString() + randomint;
		//String phoneNumber = book.getSheet("contact").getRow(7).getCell(3).getStringCellValue();
		String lastname = book.getSheet("contact").getRow(7).getCell(4).getStringCellValue();
		
		book.close();
		
		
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
		
		
		//1. login to application
		driver.findElement(By.name("user_name")).sendKeys(username);
		driver.findElement(By.name("user_password")).sendKeys(password);
		driver.findElement(By.id("submitButton")).click();
		
		
		//2. Navigate to organization module
		driver.findElement(By.linkText("Organizations")).click();
		
		
		//3. Click on "create organization" button
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		
		driver.findElement(By.name("ship_street")).sendKeys("usausa");
		
		
		//4. Enter all the details and create new organization
		driver.findElement(By.name("accountname")).sendKeys(orgName);
		//driver.findElement(By.id("phone")).sendKeys(phoneNumber);
		
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		
		Thread.sleep(3000);
		
		//5. Navigate to contacts module
		driver.findElement(By.linkText("Contacts")).click();
				
		//6. click on "create contact" button
		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
				
		//7. Enter all the details and create a new contact
		driver.findElement(By.name("lastname")).sendKeys(lastname);
		
		
		//8. Store parent window
		String parentWindow = driver.getWindowHandle();

		//9. Click on look-up window
		driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();

		//10 Switch to child window
		for (String wid : driver.getWindowHandles()) {
		    if (!wid.equals(parentWindow)) {
		        driver.switchTo().window(wid);
		        break;
		    }
		}

		// Search and select org
		driver.findElement(By.id("search_txt")).sendKeys(orgName);
		driver.findElement(By.name("search")).click();
		driver.findElement(By.xpath("//a[text()='" + orgName + "']")).click();

		// Switch back to parent window
		driver.switchTo().window(parentWindow);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
				
				
		//Validate the last name
		String actlastname = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if(actlastname.contains(lastname))
		{
			System.out.println(lastname+" information is verified ==> Pass");
		}
		else
		{
			System.out.println(lastname+" information is not verified ==> Fail");
		}
		
		
		//Validate the org name in the contact module
		String actorgname = driver.findElement(By.id("mouseArea_Organization Name")).getText();
		System.out.println(actorgname);
		if(actorgname.trim().equals(orgName))
		{
			System.out.println(orgName+" information is verified ==> Pass");
		}
		else
		{
			System.out.println(orgName+" information is not verified ==> Fail");
		}
		
		driver.quit();
	}

}
