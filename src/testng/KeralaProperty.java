package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class KeralaProperty {
	WebDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void valuePass() {
		WebElement name=driver.findElement(By.xpath("/html/body/div[4]/div/div[3]/div[1]/form/div[1]/input"));
		name.sendKeys("parvathi");
		WebElement num=driver.findElement(By.xpath("/html/body/div[4]/div/div[3]/div[1]/form/div[2]/input"));
		num.sendKeys("7625349874");
		WebElement mail=driver.findElement(By.xpath("/html/body/div[4]/div/div[3]/div[1]/form/div[3]/input"));
		mail.sendKeys("parvathi@gamil.com");
		WebElement msg=driver.findElement(By.xpath("/html/body/div[4]/div/div[3]/div[1]/form/div[4]/textarea"));
		msg.sendKeys("wanna know about property");
		WebElement button=driver.findElement(By.xpath("/html/body/div[4]/div/div[3]/div[1]/form/input"));
		button.click();
	}

}
