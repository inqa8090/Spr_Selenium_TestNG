package com.utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Utils {

	private WebDriver driver;
	private Properties prop;
	private JavascriptExecutor js;
	private static Utils util = new Utils();

	private Utils() {

	}

	public static Utils getObject() {
		if (util == null) {
			util = new Utils();
		}
		return util;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public void launchBrowser(String browserName, String url) {
		if (browserName.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browserName.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else if (browserName.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}
		js = (JavascriptExecutor) driver;
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get(url);
	}

	public void leadProperty() {

		InputStream file;
		try {
			file = new FileInputStream(System.getProperty("user.dir") + "\\src\\main\\resources\\prop.properties");
			prop = new Properties();
			try {
				prop.load(file);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public String getProperty(String keyName) {
		String propertyName = prop.getProperty(keyName);
		return propertyName;
	}

	public void sendValue(WebElement weEle, String value) {
		try {
			weEle.clear();
			weEle.sendKeys(value);
		} catch (ElementNotInteractableException e) {
			weEle.clear();
			js.executeScript("arguments[0].value='" + value + "'", weEle);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	public void click(WebElement weEle) {
		try {
			weEle.click();
		} catch (ElementNotInteractableException e) {
			js.executeScript("arguments[0].click()", weEle);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

}
