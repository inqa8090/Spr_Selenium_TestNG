package com.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.utils.Utils;

public class HomePage {

	private Utils util;

	public HomePage() {
		util = Utils.getObject();
		PageFactory.initElements(util.getDriver(), this);
	}

	@FindBy(css = "[id='user-name']")
	private WebElement userName;

	@FindBy(css = "[id='password']")
	private WebElement userPassword;

	@FindBy(css = "[id='login-button']")
	private WebElement loginBtn;

	public void loginInApp(String user, String password) {
		util.sendValue(userName, user);
		util.sendValue(userPassword, password);
		util.click(loginBtn);

	}

}
