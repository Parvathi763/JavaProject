package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FileUploadpg {
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		 driver=new ChromeDriver();
		 driver.get("https://demo.guru99.com/test/upload/");
		 driver.manage().window().maximize();
	}
	@Test
	public void fileUpload() {
	WebElement box=driver.findElement(By.xpath("/html/body/div[2]/div/div/div[1]/form/div[2]/div[1]/div/div/input"));
	box.sendKeys("C:\\Users\\parva\\OneDrive\\Pictures\\Screenshots");
	WebElement chk=driver.findElement(By.xpath("/html/body/div[2]/div/div/div[2]/form/ul/li/center/span/input"));
	chk.click();
	WebElement sub=driver.findElement(By.xpath("/html/body/div[2]/div/div/div[2]/form/ul/li/div[1]/button"));
	sub.click();
	System.out.println(sub.getText());
	
	}

}
