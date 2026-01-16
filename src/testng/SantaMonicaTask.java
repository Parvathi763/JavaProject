package testng;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SantaMonicaTask {
	WebDriver driver;
	
	@BeforeTest
	public void setUp() {
		 driver=new ChromeDriver();
		 //1
		 driver.get("https://santamonicaedu.in/");
		 driver.manage().window().maximize();
	}
	
	@Test
	public void test() throws IOException, URISyntaxException, InterruptedException {
		//2
		 WebElement logo=driver.findElement(By.xpath("/html/body/div[1]/header/div[2]/div/div/div/div/div/div[1]/a/img"));
		 
		 if(logo.isDisplayed()) {
			 System.out.println("logo is displayed");
		 }
		 else {
			 System.out.println("logo is not displayed");
		 }
		 
		 Thread.sleep(10000);
		 //3
		 
		 List<WebElement> li=driver.findElements(By.tagName("a"));
		 for (WebElement link:li) {
			 String links=link.getAttribute("href");
			 Validation(links);
		 }
		
		
	}

	private void Validation(String links) throws IOException, URISyntaxException {
			URI ob=new URI(links);
			HttpURLConnection obj=(HttpURLConnection)ob.toURL().openConnection();
			if(obj.getResponseCode()==404) {
				System.out.println("broken link------------->"+links);
			}
			
			else if(obj.getResponseCode()==200){
				System.out.println("sucessful link---------->"+links);
			}
			
			else {
				System.out.println("otherlinks----------->"+links);
			}
		
	}
	
	@Test
	public void test2() {
		
		//4,5,6
		driver.findElement(By.xpath("/html/body/div[1]/header/div[2]/div/div/div/div/div/div[3]/nav/div/ul/li[3]/a")).click();
		ArrayList<String>Windowdtls=new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(Windowdtls.get(1));
		System.out.println("the title is"+driver.getTitle());
		driver.close();
		
	
		 //driver.switchTo().window(Windowdtls.get(0));
		
            //7
	
		   Actions act=new Actions(driver);
		   WebElement abt=driver.findElement(By.xpath("/html/body/div[1]/header/div[2]/div/div/div/div/div/div[3]/nav/div/ul/li[4]/a"));
		   act.moveToElement(abt);
		   act.perform();
		   WebElement prf=driver.findElement(By.xpath("/html/body/div[1]/header/div[2]/div/div/div/div/div/div[3]/nav/div/ul/li[4]/ul/li[1]/ul/li[1]/a"));
		   prf.click();
		 
		  
		  JavascriptExecutor js=(JavascriptExecutor)driver;
		  js.executeScript("window.scrollBy(0,1500)","");
		  
		  WebElement career=driver.findElement(By.xpath("/html/body/div[1]/footer/div[1]/div/div/div[2]/div/div/ul/li[9]/a"));
		  career.click();
		 
		 
	}
	   
	 
	

}
