package junit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeXpathFb {
ChromeDriver driver;
@Before
public void setUp() {
	driver=new ChromeDriver();
	driver.get("https://www.facebook.com/");
	driver.manage().window().maximize();
}
@Test
public void relxpathFblogin() {
	WebElement username= driver.findElement(By.xpath("//input[@name='email']"));
	username.sendKeys("phhddju@gmail.com");
	WebElement password=driver.findElement(By.xpath("//input[@name='pass']"));
	password.sendKeys("abc123");
	WebElement login =driver.findElement(By.xpath("//button[@type='submit']"));
	login.click();
}
@After
public void tearDown() {
	//driver.close();
}

}
