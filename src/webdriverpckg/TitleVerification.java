package webdriverpckg;

import org.openqa.selenium.chrome.ChromeDriver;

public class TitleVerification {

	public static void main(String[] args) {
		ChromeDriver  driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		String expTitle="facebook";
		String ActualTitle=driver.getTitle(); // to get the title of web
		
		
		if(expTitle.equals(ActualTitle))
		{
			System.out.println("pass");
			
		}
		
		else
		{
			System.out.println("fail");
		}
		driver.close(); // used to close the current window
		driver.quit(); // used to close the entire window
		

	}

}
