package selfpractice;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoJunit {
	ChromeDriver driver;
	
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.myntra.com/?utm_source=dms_google&utm_medium=dms_searchbrand_cpc&utm_campaign=dms_google_searchbrand_cpc_Search_Brand_Myntra_Brand_India_BM_TROAS_SOK_New&gad_source=1&gad_campaignid=20443628324&gbraid=0AAAAADoxBh4a6tjaLeqL4wpvjccszBHIM&gclid=Cj0KCQiAubrJBhCbARIsAHIdxD_MTvys-_Aj3RF8mamCzR4fhcMIBpfRUCRrQ8EHzvXic3ThA4lkhSsaAhC0EALw_wcB");
		driver.manage().window().maximize();
	}
	
	@Test
	public void testing() {
		String page=driver.getPageSource();
		
		if(page.contains("Women"))
		{
			System.out.println("test pass");
		}
		else
		{
			System.out.println("test fail");
		}
		
		String expTitle="myntra";
		String ActualTitle= driver.getTitle();
		
		if(expTitle.equals(ActualTitle))
		{
			System.out.println("title are same");
		}
		else 
		{
			System.out.println("title are different");
		}
			
		
		
	}	
		
		@After
		public void teardown() {
			
			driver.close();
		}
		
		
		
	}
	
	
	


