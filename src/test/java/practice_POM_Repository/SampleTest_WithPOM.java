package practice_POM_Repository;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class SampleTest_WithPOM 
{
	@FindBy(name="user_name")
	WebElement usernametextfield;
	
	@FindBy(name="user_password")
	WebElement passwordtextfield;
	
	@FindBy(id="submitButton")
	WebElement loginButton;
	

	@Test
	public void sampleTest()
	{
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("http://49.249.28.218:8888/index.php?module=Contacts&action=index");
		
		PageFactory.initElements(driver, this);
		usernametextfield.sendKeys("admin");
		passwordtextfield.sendKeys("admin");
		
		driver.navigate().refresh();
		
		usernametextfield.sendKeys("admin");
		passwordtextfield.sendKeys("admin");
		
		loginButton.click();
		
		
//		SampleTest_WithPOM obj1 = new SampleTest_WithPOM();
//		obj1.usernametextfield.sendKeys("admin");
//		obj1.passwordtextfield.sendKeys("admin");
//		obj1.loginButton.click();
	}

}
