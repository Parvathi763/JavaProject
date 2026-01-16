package testng;



import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class HardAssertion {
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void titleVerification() {
		
		String expTitle="facebook login";
		String acttitle=driver.getTitle();
	     Assert.assertEquals(expTitle,acttitle);
	     System.out.println("both are same");
		
	}
	
		
	
	

}
