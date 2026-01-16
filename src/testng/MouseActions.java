package testng;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MouseActions {
	
	WebDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver= new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void mouseActions() throws InterruptedException {
		WebElement rightclick= driver.findElement(By.xpath("html/body/span"));
		WebElement button=driver.findElement(By.xpath("html/body/button"));
		Actions act=new Actions(driver);
		act.contextClick(rightclick).perform();
		WebElement optn=driver.findElement(By.xpath("html/body/ul/li[3]"));
		optn.click();
		Alert a=driver.switchTo().alert();
		a.accept();
		Thread.sleep(5000);
		act.doubleClick(button);
		act.perform();
		Alert b=driver.switchTo().alert();
		System.out.println(b.getText());
		
	
	}

}
