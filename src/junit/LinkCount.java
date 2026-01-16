
package junit;

import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkCount {
 ChromeDriver driver;
 
 @Before
 public void setUp() {
 driver=new ChromeDriver();
 driver.get("https://en-gb.facebook.com/");
 
 }
 @Test
 public void linkCount() {
	 List <WebElement> li= driver.findElements(By.tagName("a"));
	 int linkcount=li.size();
	 System.out.println(linkcount);
	 
	  for(WebElement linkdtls:li) {
		  String link=linkdtls.getAttribute("href");
		  String linkText=linkdtls.getText();
		  System.out.println(link+"-------->"+linkText);
		  
	  }
	  
	 
		  
	  }
 @After
 public void tearDown() {
	 //driver.close();
	 
 }
	 
	 
 
}
