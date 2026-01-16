package junit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class PageSourceJunit {
	ChromeDriver driver;
	
	@Before
	public void Setup() {
		driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void PageSource() {
		String page= driver.getPageSource();
		
		if(page.contains("Gmail"))
		{
			System.out.println("test got passed");
		}
		
		else 
		{
			System.out.println("test got failed");
		}
	}
	
	@After
	public void stop() {
		driver.close();
	}
	
	

}
