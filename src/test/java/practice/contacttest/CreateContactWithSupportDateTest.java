package practice.contacttest;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CreateContactWithSupportDateTest {

	public static void main(String[] args) throws IOException 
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
		int randomint = randomobj.nextInt(1000);
		
		FileInputStream fis1 = new FileInputStream("./Data/Excel_File/org_Data.xlsx");
		Workbook book = WorkbookFactory.create(fis1);
		String lastname=book.getSheet("contact").getRow(4).getCell(2).toString() + randomint;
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
		
		//2. Navigate to contacts module
		driver.findElement(By.xpath("//a[text()='Contacts']")).click();
		
		//3. click on "create contact" button
		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
		
		//4. Enter all the details and create a new contact
		driver.findElement(By.name("lastname")).sendKeys(lastname);
		
		//Start date
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		String current_date = sdf.format(new Date());
		
		//end date	
		Calendar cal = sdf.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, 30);
		String date_for_30days = sdf.format(cal.getTime());
		
		
		driver.findElement(By.name("support_start_date")).clear();
		driver.findElement(By.name("support_start_date")).sendKeys(current_date);
		
		driver.findElement(By.name("support_end_date")).clear();
		driver.findElement(By.name("support_end_date")).sendKeys(date_for_30days);
		
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		

		//Verify start date
		String actstartdate = driver.findElement(By.id("dtlview_Support Start Date")).getText();
		if(actstartdate.equals(current_date))
		{
			System.out.println(current_date+"information is verified ==> PASS");
		}
		else
		{
			System.out.println(current_date+"information is not verified ==> FAIL");
		}
		
		//Verify start date
			String actenddate = driver.findElement(By.id("dtlview_Support End Date")).getText();
			if(actenddate.equals(date_for_30days))
			{
				System.out.println(actenddate+"information is verified ==> PASS");
			}
			else
			{
				System.out.println(actenddate+"information is not verified ==> FAIL");
			}
		
			
				
		

	}

}
