package UIAutomationTechniques;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AlertTest {
	WebDriver driver;

	@Test
	public void dropdownvalidation() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();

		// 1. Handle simple alert
		WebElement alertbtn = driver.findElement(By.xpath("//button[text()='Click for JS Alert']"));
		alertbtn.click();
		Alert alert = driver.switchTo().alert();
		alert.accept(); // Click OK
		alert.dismiss(); //Click Cancel
		driver.quit();

	}

}
