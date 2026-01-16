package selfpractice;

import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartLinkno {
	ChromeDriver driver;
	 ;
	
	@Before
	public void setUp() throws InterruptedException {
		driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		//Thread.sleep(7000);
	}
	@Test
	public void linkCount() {
		List<WebElement> linkno=driver.findElements(By.tagName("a"));
		int count=linkno.size();
		System.out.println(count);
		
		
		for(WebElement linkchara:linkno) {
			String link=linkchara.getAttribute("href");
			System.out.println(link);
		}
	}
	
	@After
	public void tearDown() {
		//driver.close();
	}

}
