package practice_POM_Repository;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class Auto_HealingTest 
{
	@FindBy(name="user_name")
	WebElement ele1;
	
	@FindBy(name="user_password")
	WebElement ele2;
	
//	@FindAll({
//				@FindBy(id="submitButton"),
//				@FindBy(xpath="//input[@type='submit']"),
//				@FindBy(xpath="(//input[@value='Login'])[2]")
//			 })
	
//	@FindBys({
//				@FindBy(id="submitButton"),
//				@FindBy(xpath="//input[@type='submit']"),
//				@FindBy(xpath="(//input[@value='Login'])[2]")
//			 })
	@FindBy(id="submitButton")
	WebElement ele3;
	
	
	@Test
	public void sampleTest()
	{
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("http://49.249.28.218:8888/index.php?module=Contacts&action=index");
		
		Auto_HealingTest sobj = PageFactory.initElements(driver, Auto_HealingTest.class);
		
		sobj.ele1.sendKeys("admin");
		sobj.ele2.sendKeys("admin");
		sobj.ele3.click();
	}
}
