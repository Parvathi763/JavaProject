package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AmazonPg {
	WebDriver driver;
	
	@BeforeTest
	public void setUp() throws InterruptedException {
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		Thread.sleep(5000);
	}
	
	@Test
	public void amazon() throws InterruptedException {
		WebElement mob=driver.findElement(By.xpath("/html/body/div[1]/header/div/div[6]/div[2]/div/div/ul/li[5]/div/a"));
		mob.click();
		WebElement grmb=driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[2]/div[3]/div[1]/div/section/div/div/div[2]/div[2]/div/ol/li[1]/a/div/div/img"));
		grmb.click();
		WebElement mb=driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[2]/div[3]/div[6]/div/div/div[4]/div[1]/span/div/div/div[1]/span/a/div/img"));
		mb.click();
		JavascriptExecutor js=(JavascriptExecutor)driver;  // JavascriptExecutor used to scroll down the page 
		js.executeScript("window.scrollBy(0,500)","");
		
		WebElement butt=driver.findElement(By.xpath("/html/body/div[1]/div[1]/div/div[5]/div[1]/div[4]/div/div[1]/div/div[1]/div/div/div[2]/div/div[2]/div/form/div/div/div[39]/div[1]/span/span/span/input"));
		butt.click();
		
		Thread.sleep(3000);
		WebElement gcart=driver.findElement(By.xpath("/html/body/div[1]/div[1]/div/div[1]/div[2]/div/div[3]/div/div[1]/span/span/a"));
		gcart.click();
	}

}
