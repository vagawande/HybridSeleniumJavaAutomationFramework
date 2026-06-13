package UIAutomationTechniques;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class brokenLinksTest {
	
	WebDriver driver;

	@BeforeClass
	public void browsersetup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
	}
	
	@Test(enabled=true, priority=0) 
	public void verifyBrokenLinks() {
		//Get all the anchor tags & store it in List called as link
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("Total Count: "+links.size());
		//iterate through all the links
		for(int i=0; i<links.size();i++) {
			String url= links.get(i).getAttribute("href");
			if(url==null || url.isEmpty() || url.startsWith("javascript")) {
				continue;
			}
			
			try {
				HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
				connection.setReadTimeout(5000);
				connection.connect();
				
				//need response from server
				int responsecode = connection.getResponseCode();
				
				if(responsecode>=400) {
					System.out.println("Broken Link: "+ url);
				} else {
					System.out.println("Valid Link: "+url);
				}
			} catch (Exception e) {
				// TODO Auto-generated catch block
				System.out.println("Exception for URL:"+url);
			} 
		}
		
	}
	
	@AfterClass
	public void tearDown() {
		driver.quit();
	}

}
