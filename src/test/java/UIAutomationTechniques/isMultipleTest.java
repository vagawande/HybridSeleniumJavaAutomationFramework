package UIAutomationTechniques;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class isMultipleTest {
	
	WebDriver driver;
	@Test
	public void dropdownvalidation() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://syntaxprojects.com/basic-select-dropdown-demo.php");
		driver.manage().window().maximize();

		// 1. Handle simple alert
		WebElement mutltiselecteddropdownlist = driver.findElement(By.xpath("//select[@multiple]"));
		Select dropdown = new Select(mutltiselecteddropdownlist);
		if(dropdown.isMultiple()) {
			dropdown.selectByVisibleText("California");
			dropdown.selectByVisibleText("Florida");
			dropdown.selectByVisibleText("Texas");
		
		List<WebElement> selectedoptions = dropdown.getAllSelectedOptions();
		System.out.println("Selected values are: ");
		
		for(int i=0; i<selectedoptions.size(); i++) {
			WebElement option = selectedoptions.get(i);
			System.out.println(option.getText());
		} 
	} else {
			System.out.println("This is NOT a multi-select dropdown.");
		}
		driver.quit();
	}

}
