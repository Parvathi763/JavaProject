package junit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButtonRediff {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	
	@Test
	public void radioButton() {
		 WebElement a=driver.findElement(By.xpath("//*[contains(@name,'gender')]"));
		 
		 if(a.isSelected()) {
			 System.out.println("gender selected");
		 }
		 
		 else {
			 System.out.println("not selected");
		 }
	}
	
	@After
	public void tearDown() {
		//driver.close();
	}

}
