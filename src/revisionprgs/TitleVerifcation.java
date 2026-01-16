package revisionprgs;

import org.openqa.selenium.chrome.ChromeDriver;

public class TitleVerifcation {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.camerry.in/");
		String exptitle="camerry";
		String acttitle= driver.getTitle();
		
		if(exptitle.equals(acttitle)) {
			System.out.println("test pass");
		}
		else {
			System.out.println("test fail");
		}
	}

}
