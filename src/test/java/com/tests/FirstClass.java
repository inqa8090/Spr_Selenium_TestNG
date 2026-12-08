package com.tests;

import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.pages.HomePage;
import com.utils.BaseTest;
import com.utils.Utils;

public class FirstClass extends BaseTest {

	@Test(testName = "Verify Login is working fine in the application")
	@Parameters("browserName")
	public void verifyLoginScenarioes(@Optional("chrome") String browser) {
		HomePage homePg = new HomePage();
		homePg.loginInApp(util.getProperty("userName"), util.getProperty("password"));

	}

}
