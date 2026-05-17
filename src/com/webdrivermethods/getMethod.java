package com.webdrivermethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class getMethod {

	public static void main(String[] args) {

		WebDriver d;

		ChromeDriver driver = new ChromeDriver();

		//FirefoxDriver driver1 = new FirefoxDriver();

		driver.get("https://www.myntra.com/");
		
		//driver.manage().window().maximize().
		
		

	
		 
		  driver.navigate().back();
		  
	}
}
