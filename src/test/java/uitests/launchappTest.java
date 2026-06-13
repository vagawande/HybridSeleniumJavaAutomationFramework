package uitests;

import org.testng.annotations.Test;

import base.BaseTest;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.Assert;
import pageobjects.LoginPage;

@Listeners(listeners.TestListener.class)
public class launchappTest extends BaseTest {

	LoginPage page;

	@BeforeClass
	public void pageSetup() {
		page = new LoginPage(driver);
	}

	@Test(priority = 0, enabled = true)
	public void launchappandvalidatetitle() {

		String actualpagetitle = driver.getTitle(); // return swag labs
		String expectedpagetitle = "Swag Labs";
		Assert.assertEquals(actualpagetitle, expectedpagetitle);
		log.info("Page title asserted successfully");
		Assert.assertTrue(page.isusernamedisplayed());
		Assert.assertTrue(page.ispassworddisplayed());
		Assert.assertTrue(page.isloginbuttondisplayed());
	}

	@Test(priority = 1, enabled = true)
	public void invalidLoginTest() {

		page.logintoapplication("wrong_user", "wrong_pass");
		String error = page.geterrormessage();
		Assert.assertTrue(error.contains("Username and password do not match"));
		log.info("Error message displaying successfully");
	}

	@Test(priority = 2, enabled = true)
	public void emptyCredentialsTest() {
		driver.navigate().refresh();
		page.clicklogin();
		String error = page.geterrormessage();
		Assert.assertTrue(error.contains("Username is required"));
		log.info("Error message for input error displaying successfully!");
	}

	@Test(priority = 3, enabled = true)
	public void lockedUserTest() {
		driver.navigate().refresh();
		page.logintoapplication("locked_out_user", "secret_sauce");
		String error = page.geterrormessage();
		Assert.assertTrue(error.contains("locked out"));
		log.info("Error message 'Locked out' displaying successfully!");
	}

	@Test(priority = 4, enabled = true)
	public void logintoapp() {
		driver.navigate().refresh();
		page.logintoapplication("standard_user", "secret_sauce");
		// after login
		String currentUrl = driver.getCurrentUrl();
		Assert.assertTrue(currentUrl.contains("inventory"));
		log.info("User logged in successfully!");
	}

	@Test(priority = 5, enabled = true)
	public void logoutTest() {
		page.logouttoapplication();
		Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo"));
		log.info("User logged out successfully!");
	}

}