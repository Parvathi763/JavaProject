package testng;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGDemo {
	
	ChromeDriver driver;
	
	
	@BeforeTest
	public void setUp() {
		System.out.println("browser opening");
	}
	
	@BeforeMethod // till run before each  test 
	public void urlopening() {
		System.out.println("url opening");
	}
	
	@Test(enabled = true, groups = "smoke") //we can give true . false= wont run , true= will run
	public void test1() {
		System.out.println("test 1");
	}
	
	@Test (priority = 0, groups="smoke") // prioritize testing   // groups means grouping more than 1 tests
	public void test2() {
		System.out.println("test 2");
	}
	
	@Test (invocationCount = 2) // repeat testing  
	public void test3() {
		System.out.println("test 3");
	}
	
	@Test (dependsOnMethods = {"test1"}) //which means this test will run after the test that its depends on if we enable the depended test as false this test wont run
	public void test4() {
		System.out.println("test 4");
	}
	
	@AfterMethod // run after each test
	public void aftmetho() {
		System.out.println("report generation");
	}
	
	@AfterTest
	public void tearDown() {
		System.out.println("browser closing");
	}

}
