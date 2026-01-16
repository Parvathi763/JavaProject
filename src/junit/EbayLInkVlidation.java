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

public class EbayLInkVlidation {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.ebay.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void linkGet() throws MalformedURLException, IOException, URISyntaxException {
		List<WebElement>li=driver.findElements(By.tagName("a"));
		int count=li.size();
		System.out.println(count);
		for(WebElement linkdlts:li) {
			String link=linkdlts.getAttribute("href");
			verify(link);
		}
	}

	private void verify(String link) throws MalformedURLException, IOException, URISyntaxException {
		try {
		
		URI ob=new URI(link);
		HttpURLConnection cons=(HttpURLConnection) ob.toURL().openConnection();
		if(cons.getResponseCode()==200) {
			System.out.println("successful link------->"+link);
		}
		else if(cons.getResponseCode()==404) {
			System.out.println("broken link-------->"+link);
		}
		else 
		{
			System.out.println("other links------->"+link);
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
