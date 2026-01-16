package junit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffContains {
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void containRediff() {
		WebElement  fullname =driver.findElement(By.xpath("//*[contains(@name,'name')]"));
		fullname.sendKeys("parvathi");
		WebElement email=driver.findElement(By.xpath("//*[contains(@name,'login')]"));
		email.sendKeys("parvathi@gmail.com");
	}
	@After
	public void tearDown() {
		//driver.close();
	}

}
