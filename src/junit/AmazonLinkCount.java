package junit;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonLinkCount {
	ChromeDriver driver;
	 @Before
	 public void setUp() throws InterruptedException {
		 driver=new ChromeDriver();
		 driver.get("https://www.amazon.in/");
		 Thread.sleep(5000);
		 driver.manage().window().maximize();	 
	 }
	 
	 @Test
	 public void numberofLink() {
		 List<WebElement> count=driver.findElements(By.tagName("a"));
		 int Linkcount=count.size();
		 System.out.println(Linkcount);
		 
		 for(WebElement linkdlts:count) {
			 String link=linkdlts.getAttribute("href");
			 String linktext=linkdlts.getText();
			 System.out.println(linktext+"------------>"+link);
		 }
	 }

}
