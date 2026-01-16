package revisionprgs;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CamerryLocator {
	
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.camerry.in/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void locators() {
		driver.findElement(By.xpath("html/body/header/nav/div/div[2]/div/ul/li[4]/a")).click();
		driver.findElement(By.xpath("//input[@name='name']")).sendKeys("parvathi");
		driver.findElement(By.name("email")).sendKeys("parvathi@gmail.com");
		driver.findElement(By.id("address")).sendKeys("parvathiroad");
		
	}
	
	
	@After
	public void tearDown() {
		//driver.close();
	}

}
