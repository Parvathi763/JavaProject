package selfpractice;

import org.openqa.selenium.chrome.ChromeDriver;

public class AutomationFirstDay {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
        String ExpTitle="facebook";
        String AcutualTitle= driver.getTitle();
        
        if(ExpTitle.equalsIgnoreCase(AcutualTitle))
        {
        	System.out.println("pass the test");
        }
        else
        {
        	System.out.println("failed the test");
        }
        
        driver.close();
        driver.quit();
	}

}
