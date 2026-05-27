package PlaywrightTest001;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class LoginTestHRM extends BaseTest {

	@Test
	public void testverify() {
		LoginPage loginpage = new LoginPage(page);

		// naviagate to login page 
		test.info("Navigate The login page ");
		loginpage .navigatepage("https://opensource-demo.orangehrmlive.com/");

		// perform logintest
		test.info("Enter username and password ");
		HomePage homepage=loginpage.login("Admin","admin123");

		// verify dashboard 
		test.info("verify the dashboard");
		Assert.assertEquals(homepage.getdashboardTitle(), "Dashboard");

		//Assert.assertEquals(false, null);
		test.info("all step are completed : ");

	}
	@Test
	public void loginTest2() {
		test.info("skipping  test");
		throw new SkipException("Skipping this test");
	}
	@Test
	public void LoginTest3() {
	
		LoginPage loginpage = new LoginPage(page);

		// naviagate to login page 
		test.info("Navigate The login page ");
		loginpage .navigatepage("https://opensource-demo.orangehrmlive.com/");

		// perform logintest
		test.info("Enter username and password ");
		HomePage homepage=loginpage.login("Admin","admin123");

		// verify dashboard 
		test.info("verify the dashboard");
		//Assert.assertEquals(homepage.getdashboardTitle(), "Dashboard");

		//Assert.assertEquals(false, null);
		test.info("all step are completed : ");

	
	
	
	
	}
	
}
