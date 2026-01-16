package selfpractice;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AttributeValue {
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver= new ChromeDriver();
		driver.get("https://www.nykaa.com/");
		
	}
	@Test
	public void attributeValue() {
	 WebElement button=driver.findElement(By.xpath("//button[@kind='primary']"));
	 String value=button.getText();
	 System.out.println(value);
	}
	@After
	public void tearDown() {
		//driver.close();
	}

}
