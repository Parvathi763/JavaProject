package testng;


import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DataDrivenPg {
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp(){
		
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
	}
	
	
	@Test
	public void test() throws IOException {
		FileInputStream file=new FileInputStream ("C:\\Users\\parva\\OneDrive\\Desktop\\Book1.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(file);
		XSSFSheet sht=wb.getSheet("Sheet1");
		int rowCount= sht.getLastRowNum();
		System.out.println(rowCount);
		
		for(int  i=1;i<=rowCount;i++) {
			 String username=sht.getRow(i).getCell(0).getStringCellValue();
			 String password=sht.getRow(i).getCell(1).getStringCellValue();
			 driver.findElement(By.name("email")).clear();
			 driver.findElement(By.name("email")).sendKeys(username);
			 driver.findElement(By.name("pass")).clear();
			 driver.findElement(By.name("pass")).sendKeys(password);
			 driver.findElement(By.name("login")).click();
			}
		
	}

}
