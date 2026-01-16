package testng;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TrivagoPg {
	
	WebDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.trivago.in/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void trivago() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div/div/fieldset/button/span/span[2]/span[2]")).click();
		datePickerMethod("May 2026","20");
	}

	private void datePickerMethod(String expmonth, String exdate) {
		{
			while(true) {
				String month=driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div/div[2]/div/div/div/div[1]/div/div[1]/h3")).getText();
				System.out.println(month);
				if(month.equals(expmonth))
				{
					break;
				}
				
				else
				{
					driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div/div[2]/div/div/div/div[1]/button[2]/span")).click();			}
			}
			
			
		}
		
		List<WebElement> dates=driver.findElements(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div/div[2]/div/div/div/div[1]/div/div[1]/div[2]/button/time"));
		
		for(WebElement d:dates) {
			String datetext=d.getText();
			if(datetext.equals(exdate))
			{
				d.click();
				break;
			}
		}
		
	}

}
