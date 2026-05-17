package com.jsedemo;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class JSEDemo {

	public static void jseToScrollWindow() {

		RemoteWebDriver driver = new ChromeDriver();

		driver.get("https://www.myntra.com");

		driver.manage().window().maximize();

		// JavascriptExecutor jse = (JavascriptExecutor)driver;

		 //driver.executeScript("window.scrollBy(0,1200)");
		
		driver.executeScript("window.scrollBy(0, 1800)");

		 //driver.executeScript("window.scrollBy(0,argument[0])", 2000,800);


	}

	public static void main(String[] args) {
		jseToScrollWindow();
	}
}
