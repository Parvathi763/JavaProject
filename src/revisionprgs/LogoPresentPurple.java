package revisionprgs;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LogoPresentPurple {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.purplle.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void logoPresent() {
	
		WebElement logo=driver.findElement(By.xpath("html/body/app-root/div/div/app-header/header/div[2]/div/div/div/div[2]/img"));
		
		if(logo.isDisplayed()) {
			System.out.println("logo is present");
		}
		
		else {
			
			System.out.println("logo is absent");
		}
	}
	
	@After
	public void tearDown() {
		//driver.close();
	}
	
	

	}

