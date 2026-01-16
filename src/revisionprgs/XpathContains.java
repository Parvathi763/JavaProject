package revisionprgs;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathContains {
ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void Contains() {
		 WebElement mail= driver.findElement(By.xpath("//*[contains(@name,'altemail')]"));
		 mail.sendKeys("parvathi@gmail.com");
	}
	
	@After
	public void tearDown() {
		//driver.close();
	}
}



