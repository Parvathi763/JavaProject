package selfpractice;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PurpleLinkCount {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.purplle.com/?srsltid=AfmBOoolaaUwxuU0jScJOcjvuZg4dJkcEfHU9czYkJ3-FwBCv0FHKhTn");
		driver.manage().window().maximize();
	}
	
	@Test
	public void linkCount() {
		List <WebElement> linkco = driver.findElements(By.tagName("a"));
		int count=linkco.size();
		System.out.println(count);
		
		for(WebElement dtls:linkco) {
			String link=dtls.getAttribute("href");
			System.out.println(link);
		}
		
	}
	

}
