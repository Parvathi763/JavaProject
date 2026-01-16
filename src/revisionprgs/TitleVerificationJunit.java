package revisionprgs;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class TitleVerificationJunit {
	ChromeDriver driver;
	
	@Before
	
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.camerry.in/");
		driver.manage().window().maximize();
	}
	 
	@Test
	
	public void titleVerification() {
		String acttitle=driver.getTitle();
		String extitle="camerry";
		
		if(extitle.equals(acttitle)) {
			 System.out.println("title same");
			
		}
		
		
		else {
			System.out.println("title not same");
		}
	}
	
	@After
	public void tearDown() {
		//driver.close();
	}

}
