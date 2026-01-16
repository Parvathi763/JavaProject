package testng;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Set;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DataDrivenKeralaPropertyPg {

	WebDriver driver;
	
	@BeforeTest
	
	public void setUp() {
	 driver=new ChromeDriver();
	driver.get("https://keralaproperty.in/member/login/");
	driver.manage().window().maximize();
		
	}
	
	@Test
	public void test() throws IOException, InterruptedException {
	FileInputStream file=new FileInputStream ("C:\\Users\\parva\\OneDrive\\Desktop\\Book2.xlsx");
	XSSFWorkbook wb=new XSSFWorkbook(file);
	XSSFSheet sht1=wb.getSheet("page1");
	int rowCount= sht1.getLastRowNum();
	System.out.println(rowCount);
	
	for(int  i=1;i<=rowCount;i++) {
		 String username=sht1.getRow(i).getCell(0).getStringCellValue();
		 String password=sht1.getRow(i).getCell(1).getStringCellValue();
		 driver.findElement(By.name("ulogin")).clear();
		 driver.findElement(By.name("ulogin")).sendKeys(username);
		 driver.findElement(By.name("upass")).clear();
		 driver.findElement(By.name("upass")).sendKeys(password);
		 driver.findElement(By.id("sub_logbtn")).click();
		 Thread.sleep(2000);
	}
	
	
	    String actual=  driver.getTitle();
	    String ecptitle= driver.getTitle();
	    
	    if(ecptitle.equals(actual)) {
	    	driver.findElement(By.xpath("/html/body/div[3]/div/div/div[1]/div/ul/li[5]/a")).click();
	    }
	    
	  }
	

	
}
