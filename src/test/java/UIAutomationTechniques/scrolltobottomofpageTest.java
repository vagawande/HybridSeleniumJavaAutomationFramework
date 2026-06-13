package UIAutomationTechniques;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class scrolltobottomofpageTest {
	
WebDriver driver;
	
	@Test
	public void scrollintoBottomOfPageTest() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.selenium.dev/documentation/webdriver/");
		driver.manage().window().maximize();
		
		JavascriptExecutor jse= (JavascriptExecutor) driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(5000);
		driver.quit();
	}
	

}
