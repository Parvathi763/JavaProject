package webdriverpckg;

import org.openqa.selenium.chrome.ChromeDriver;

public class PageContainsPg {

	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
	    String page =driver.getPageSource();

		
		if(page.contains("Gmail"))
		{
			System.out.println(" Test is pass");
		}
		else
		{
			System.out.println(" Test is fail");
		}

	}

}
