package junit;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.junit.Test;

public class ResponseCode {
	String baseUrl="https://www.facebook.com/";
	
	@Test
	public void responseCode() throws URISyntaxException, MalformedURLException, IOException {
		URI ob=new URI(baseUrl);
		HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
		int responsecode=con.getResponseCode();
		System.out.println(responsecode);
		
		if(responsecode==200) {
			System.out.println("successful link");
		}
		else if(responsecode==404) {
			System.out.println("broken link");
		}
		else {
			System.out.println("other links");
		}
	}


}
