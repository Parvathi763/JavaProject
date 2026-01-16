package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginValidationKp {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/");
	}
	
	@Test
	public void loginValidation() throws InterruptedException {
		
		driver.findElement(By.xpath("html/body/header/div/div/a")).click();
		driver.findElement(By.name("ulogin")).sendKeys("p4974728@gmail.com");
		driver.findElement(By.name("upass")).sendKeys("parvathi@123");
		driver.findElement(By.id("sub_logbtn")).click();
		Thread.sleep(3000);
		
		String explink="https://keralaproperty.in/member/myhome/";
		String actlink=driver.getCurrentUrl();
		System.out.println(actlink);
		
		if(explink.equals(actlink)) {
			System.out.println("the link is correct");
		}
		
		else {
			System.out.println("the link is wrong");
		}
		
	}

}
