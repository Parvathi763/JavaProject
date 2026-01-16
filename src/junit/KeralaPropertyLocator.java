package junit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeralaPropertyLocator {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/");
		driver.manage().window().maximize();
	}
	@Test
	public void locatorKeralaProperty() {
		driver.findElement(By.xpath("html/body/header/div/div/a")).click();
		driver.findElement(By.name("ulogin")).sendKeys("parvathi");
		driver.findElement(By.name("upass")).sendKeys("paru123");
		driver.findElement(By.id("sub_logbtn")).click();
	}
	@After
	public void tearDown() {
		//driver.close();
	}
	
	

}
