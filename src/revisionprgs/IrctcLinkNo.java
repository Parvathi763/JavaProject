package revisionprgs;

import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IrctcLinkNo {
ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.irctc.co.in/nget/train-search");
		driver.manage().window().maximize();
	}

	
	@Test
	public void linkco() {
	   List<WebElement> num=driver.findElements(By.tagName("a"));
	   int count=num.size();
	   System.out.println(count);
	   
	   for(WebElement linkdtls:num) {
		   String link=linkdtls.getAttribute("href");
		   String linkname=linkdtls.getText();
		   System.out.println(linkname+"-------------->"+link);
		   
	   }
	
	}
	
	@After
	public void tearDown() {
		//driver.close();
	}
}
