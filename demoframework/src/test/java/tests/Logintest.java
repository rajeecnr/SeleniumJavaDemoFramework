package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import baseTest.basetest1;
import pages.Loginpage;

public class Logintest extends basetest1 {

	@Test
	public void testValidLogin() {
		Loginpage loginpage = new Loginpage(driver);
		
		loginpage.enterUsername("admin@yourstore.com");
		loginpage.enterPassword("admin");
		loginpage.clickLogin();
		System.out.println("The title of the page is " + driver.getTitle() );
		Assert.assertEquals(driver.getTitle(), "Dashboard / nopCommerce administration");		
	}

}
