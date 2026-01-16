package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class FbParameterisation {
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
	}
	@Parameters({"username","password"})
	@Test
	public void fbLoginParameterisation( String un, String pa) {
		
		driver.findElement(By.name("email")).sendKeys(un);
		driver.findElement(By.name("pass")).sendKeys(pa);
		driver.findElement(By.name("login")).click();
		
	}

}
