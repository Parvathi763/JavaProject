package junit;


import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class TitleVerificationJunit {
	ChromeDriver driver;
	
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void TitleVerification() {
		String actualTitle=driver.getTitle();
		String expTitle="Google";
		if(expTitle.equals(actualTitle))
		{
			System.out.println("test is pass");
		}
		else 
		{
			System.out.println("test is failed");
		}
	}
	
		
	@After
	public void tearDown() {
		
			//driver.close();
			
		}
	}



