package junit;

import java.io.File;
import java.io.IOException;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ElementScreenShot {
	
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/parva/OneDrive/Desktop/SOFTWARE%20TESTING/page.html");
		driver.manage().window().maximize();
	}

	@Test
	public void elementSs() throws IOException {
     WebElement button=driver.findElement(By.xpath("html/body/input[1]"));
     File butss= button.getScreenshotAs(OutputType.FILE);
     FileHandler.copy(butss, new File("./screenshot/screenshotelem.png"));
	}
}
