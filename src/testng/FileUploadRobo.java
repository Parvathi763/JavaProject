package testng;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FileUploadRobo {
	
		   WebDriver driver;
			
			@BeforeTest
			public void setUp() {
				driver=new ChromeDriver();
				driver.get("https://www.ilovepdf.com/excel_to_pdf");
				driver.manage().window().maximize();
			}
			@Test
			public void fileUpload() throws AWTException, InterruptedException {
				driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div[4]/a/span")).click();
				fileupload("\"C:\\Users\\parva\\OneDrive\\Documents\\LAUNDRY BOOKING APP TEST CASE.xlsx\"");
			}
			private void fileupload(String fp) throws AWTException, InterruptedException  {
			 StringSelection ob=new StringSelection(fp);
			 Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ob,null);
			 WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
			  Robot rob=new Robot();
			  rob.delay(3000);
			  rob.keyPress(KeyEvent.VK_CONTROL);
			  rob.keyPress(KeyEvent.VK_V);
			  rob.keyRelease(KeyEvent.VK_V);
			  rob.keyRelease(KeyEvent.VK_CONTROL);
			  rob.delay(3000);
			  rob.keyPress(KeyEvent.VK_ENTER);
			  rob.keyRelease(KeyEvent.VK_ENTER);
			  Thread.sleep(3000);
			//  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			  wait.until( ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[1]/div[1]/button/span[1]"))).click();
			  //driver.findElement(By.xpath("/html/body/div[1]/div[1]/button/span[1]")).click();		  
				
			}
			

		}


