package testng;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WindowHandlingPg2 {
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/popup.php");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() throws InterruptedException {
		String parentwnd=driver.getWindowHandle();
		System.out.println("title of the window is"+driver.getTitle());
		driver.findElement(By.xpath("/html/body/p[1]/a")).click();
		
		Set<String>windows=driver.getWindowHandles();
		for(String handles:windows) {
			if(!handles.equalsIgnoreCase(parentwnd)) {
				driver.switchTo().window(handles);
				driver.findElement(By.xpath("/html/body/form/table/tbody/tr[5]/td[2]/input")).sendKeys("abc");
				Thread.sleep(3000);
				driver.close();
			}
			
			driver.switchTo().window(parentwnd);
		}
	}
	

}
