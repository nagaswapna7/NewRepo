package practice_POM_Repository;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SampleTest_WithoutPOM {

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("http://49.249.28.218:8888/index.php?module=Contacts&action=index");
		
		WebElement ele1 = driver.findElement(By.name("user_name"));
		WebElement ele2 = driver.findElement(By.name("user_password"));
		
		ele1.sendKeys("admin");
		ele2.sendKeys("admin");
		
		driver.navigate().refresh();
		
		ele1.sendKeys("admin");
		ele2.sendKeys("admin");
		
		driver.findElement(By.id("submitButton")).click();
		
		

	}

}
