package junit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorPg {
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void loginVlidation() {
		driver.findElement(By.name("email")).sendKeys("abc@gmail.com");
		driver.findElement(By.name("pass")).sendKeys("paru123");
		driver.findElement(By.name("login")).click();
	}
	
	@After
	public void tearDown() {
		//driver.close();
	}
	
	

}
