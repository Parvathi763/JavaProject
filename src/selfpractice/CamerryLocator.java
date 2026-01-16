package selfpractice;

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
	public void locatorCamerry() {
		//driver.findElement(By.xpath("html/body/header/nav/div/div[3]/div/a/i")).click();
		driver.findElement(By.xpath("html/body/sect/footer/div/div/div/div/div[2]/span")).click();
		//driver.findElement(By.xpath("html/body/header/nav/div/div[3]/div/a[2]")).click();
		
		
		
	}
	@After
	public void tearDown() {
		//driver.close();
	}

}
