package UIAutomationTechniques;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class uploadFileTest {
	
	WebDriver driver;

	@Test
	public void dropdownvalidation() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/upload");
		driver.manage().window().maximize();
		WebElement filepath = driver.findElement(By.id("file-upload"));
		//filepath.sendKeys("\"C:\\Users\\HP\\OneDrive\\Documents\\test-file.txt\"");
		filepath.sendKeys("C:\\Users\\HP\\OneDrive\\Documents\\test-file.txt");
		
		WebElement clickuploadbtn = driver.findElement(By.id("file-submit"));
		clickuploadbtn.click();
		
		//use assertions to verify success message
		WebElement successmsg = driver.findElement(By.tagName("h3"));
		Assert.assertEquals(successmsg.getText(), "File Uploaded!");
		
		driver.quit();
	}

}
