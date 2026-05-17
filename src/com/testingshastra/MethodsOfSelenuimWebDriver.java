package com.testingshastra;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class MethodsOfSelenuimWebDriver {

	public void CheckingTheFunctionalityOfSeleniumMethod() {

		ChromeDriver driver = new ChromeDriver();

		// FirefoxDriver fd = new FirefoxDriver();

		driver.get("https://testingshastra.com");

		// fd.get("https://www.myntra.com");

		// String url = driver.getCurrentUrl();

		// String title = fd.getTitle();

		// System.out.println(title);

	}

	public static void main(String[] args) {
		new MethodsOfSelenuimWebDriver().CheckingTheFunctionalityOfSeleniumMethod();
	}
}
