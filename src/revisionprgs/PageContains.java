package revisionprgs;

import org.openqa.selenium.chrome.ChromeDriver;

public class PageContains {

	public static void main(String[] args) {
		 ChromeDriver driver=new ChromeDriver();
		 driver.get("https://www.camerry.in/");
		String content= driver.getPageSource();
		 if(content.contains("career"))
		 {
			 System.out.println("test pass");
		 }
		 else {
			 System.out.println("test fail");
		 }

	}

}
