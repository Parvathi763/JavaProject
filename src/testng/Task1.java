package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Task1 {
	WebDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() {
		String actualTitle=driver.getTitle();
		System.out.println(actualTitle);
		
		WebElement logo=driver.findElement(By.xpath("/html/body/header/div[2]/div/a[1]/img"));
		
		if(logo.isDisplayed()) {
			
			System.out.println("logo is present");
		}
		
		else {
			
			System.out.println("logo is absent");
		}
		
		
		WebElement butt=driver.findElement(By.xpath("/html/body/header/div[1]/div/div/a"));
		Actions act=new Actions(driver);
		act.moveToElement(butt);
		act.perform();
		
		WebElement ekm=driver.findElement(By.xpath("/html/body/header/div[1]/div/div/ul/li[8]/a"));
		ekm.click();
		
		JavascriptExecutor js= (JavascriptExecutor)driver;
		js.executeScript("window,scrollBy(0,250)","");
		
		WebElement dtls=driver.findElement(By.xpath("/html/body/div[3]/div/div/div[1]/div/div/div[1]/div/div/a"));
		dtls.click();
		
		WebElement name=driver.findElement(By.xpath("/html/body/div[3]/div/div/div[2]/div/div[1]/form/div[1]/input"));
		name.sendKeys("parvathi");
		WebElement phn=driver.findElement(By.xpath("/html/body/div[3]/div/div/div[2]/div/div[1]/form/div[2]/input"));
		phn.sendKeys("7735280518");
		WebElement mail=driver.findElement(By.xpath("/html/body/div[3]/div/div/div[2]/div/div[1]/form/div[3]/input"));
		mail.sendKeys("parvathi@gmail.com");
		WebElement msg=driver.findElement(By.xpath("/html/body/div[3]/div/div/div[2]/div/div[1]/form/div[4]/textarea"));
		msg.sendKeys("interested");
		WebElement button=driver.findElement(By.xpath("/html/body/div[3]/div/div/div[2]/div/div[1]/form/input"));
		button.click();
		
	}
	

}
