package testng;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameterisation {
	
	@Parameters("s")
		@Test
		public void testMetgod(String s) {
			System.out.println(s);
		}
		
	}


