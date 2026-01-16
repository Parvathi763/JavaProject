package junit;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonLinkValidationm {
	
	ChromeDriver driver;
	
	@Before
	public void setUp() throws InterruptedException {
		driver=new ChromeDriver();
		Thread .sleep(100000);
		driver.get("https://www.amazon.in/");
	}
	
	@Test
	public void link() throws MalformedURLException, IOException, URISyntaxException {
		List<WebElement>li=driver.findElements(By.tagName("a"));
		for(WebElement link:li) {
			String links=link.getAttribute("href");
			
			validation(links);
		}
	}

		
	
	private void validation(String links) throws MalformedURLException, IOException, URISyntaxException {
	        try {
	        
			URI ob=new URI(links);
		    HttpURLConnection obj=(HttpURLConnection)ob.toURL().openConnection();
		    if(obj.getResponseCode()==200) 
		    {
		    	
		    	System.out.println("sucessful link---------->"+links);
		    }
		    
		    else if (obj.getResponseCode()==404)
		    {
		    	System.out.println("broken link--------->"+links);
		    }
		    
		    else
		    {
		    	System.out.println("other links-------->"+links);
		    }
	        }
		    
		    catch(Exception g) 
		    {
		    	System.out.println(g.getMessage());
		    }
			
	
		
	}
	
	
	@After
	public void tearDown() {
		//driver.close();
		
	}

}
