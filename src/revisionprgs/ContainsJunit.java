package revisionprgs;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class ContainsJunit {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.camerry.in/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void contains() {
		String content=driver.getPageSource();
		
		if(content.contains("fashion")) {
			
			System.out.println("present");
			
		}
		
		else {
			System.out.println("absent");
		}
	}
	

}
