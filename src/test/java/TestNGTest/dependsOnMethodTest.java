package TestNGTest;

import org.testng.annotations.Test;

public class dependsOnMethodTest {
	
	@Test
	public void login() {
		System.out.println("Logged in successfully");
	}
	
	@Test (dependsOnMethods="login")
	public void dashboard() {
		System.out.println("It will be executed only if login test is passed");
	}

}
