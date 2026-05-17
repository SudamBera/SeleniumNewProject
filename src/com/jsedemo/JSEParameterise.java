package com.jsedemo;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class JSEParameterise {

	public static void parameretiseJSEDemo() {

	  WebDriver  driver = new FirefoxDriver();

		driver.get("https://www.myntra.com");
		driver.manage().window().maximize();
		
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		
	jse.executeScript("window.scrollBy(0,argument[1])",800,2000);

	}
	
	 public static void main(String[] args) {
		
		 parameretiseJSEDemo();
	}

}
