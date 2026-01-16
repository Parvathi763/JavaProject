package junit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertHandling {
	ChromeDriver driver;
	//alert interface web based/application based popups
	
	@Before
	public void setUp() {
		
	driver=new ChromeDriver();
	driver.get("file:///C:/Users/parva/OneDrive/Desktop/SOFTWARE%20TESTING/page.html");
	driver.manage().window().maximize();
	
	}
	
	@Test
	public void alert() {
		driver.findElement(By.xpath("//input[@type='button']")).click(); // alert interface
		Alert a=driver.switchTo().alert();//to switch to alert pop from the web page
		System.out.println(a.getText());
		a.accept();//to accept the alert
		//a.dismiss();//to dismiss the alert
		driver.findElement(By.xpath("//input[@name='firstname']")).sendKeys("parvathi");
		driver.findElement(By.xpath("//input[@name='lastname']")).sendKeys("r");
		driver.findElement(By.xpath("//input[@value='Submit']")).click();
	}
	@After
	public void tearDown() {
		//driver.close();
	}
}
