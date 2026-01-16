package junit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffXpathAbso {
	ChromeDriver driver;
	
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		
	}
	@Test
	public void xpathAbsolute() {
		driver.findElement(By.xpath("html/body/div/div[2]/form/div/div[2]/input")).sendKeys("lakshmi");
		driver.findElement(By.xpath("html/body/div[2]/div[2]/form/div/div[3]/div/input")).sendKeys("parvathi");
		driver.findElement(By.xpath("html/body/div[2]/div[2]/form/div/div[4]/input")).click();
		driver.findElement(By.xpath("html/body/div[2]/div[2]/form/div/div[6]/div/input")).sendKeys("parvathi@123");
        driver.findElement(By.xpath("html/body/div[2]/div[2]/form/div/div[6]/div/span")).click();
        driver.findElement(By.xpath("html/body/div[2]/div[2]/form/div/div[7]/div/input")).sendKeys("parvathi@123");
        driver.findElement(By.xpath("html/body/div[2]/div[2]/form/div/div[7]/div/span")).click();
       
        }
	
	@After
	public void tearDown() {
		//driver.close();
	}

}
