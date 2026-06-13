package TestNGTest;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.edge.EdgeDriver;

public class parameterizationTest {

	WebDriver driver;

	@Test
	@Parameters({ "browser", "env" })
	public void launchapp(String browser, String env) {
		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}

		String url = "";

		if (env.equalsIgnoreCase("qa")) {
			url = "http://www.ajayautomates.com/";
		} else if (env.equalsIgnoreCase("prod")) {
			url = "https://prod.ajayautomates.com/";
		}

		driver.get(url);
		driver.quit();

	}

}
