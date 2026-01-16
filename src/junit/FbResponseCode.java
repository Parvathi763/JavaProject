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

public class FbResponseCode {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
			
	}
	@Test
	public void responseCodeValidation() throws MalformedURLException, URISyntaxException, IOException {
		List<WebElement> li=driver.findElements(By.tagName("a")); //all links
	    for(WebElement linkdtls:li)
	    {
	    	String link=linkdtls.getAttribute("href");
			verify(link);
			
	    }
	}
	private void verify(String link) throws URISyntaxException, MalformedURLException, IOException {
		try {
		URI ob=new URI(link);
		HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
		if(con.getResponseCode()==200) 
		{
			System.out.println("successful link---------->"+link);
		}
		else if(con.getResponseCode()==404) 
		{
			System.out.println("broken link----------->"+link);
		}
		
		else
		{
			System.out.println("other link---------->"+link);
		}
		
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
  
	}
	
	@After
	public void tearDown() {
		//driver.close();
	}

}
