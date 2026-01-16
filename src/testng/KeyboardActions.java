package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class KeyboardActions {
	
	WebDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	@Test
	public void copyPaste() {
		WebElement fullname=driver.findElement(By.xpath("//input[contains(@name,'name')]"));
		WebElement emailid= driver.findElement(By.xpath("html/body/div[2]/div[2]/form/div/div[3]/div/input"));
		fullname.sendKeys("parvathir");
		Actions act=new Actions(driver);
		act.keyDown(fullname,Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL);
		act.keyDown(fullname,Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL);
		act.keyDown(emailid,Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);
		act.perform();
	}

}
