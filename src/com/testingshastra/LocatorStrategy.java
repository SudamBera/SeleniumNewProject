package com.testingshastra;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorStrategy {
	
	
	public void verifyTofindWebElementUsingLocatorStrategy() {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.testingshastra.com");
		
By by = By.xpath("/html/body/div[2]/div[2]/div[2]/div/div/div/article/section/section[2]/div[2]/section/div/div/div/div/div/div/div/div[3]/button");
		// testingshastra1stinfoelementxpath
		
		WebElement element =driver.findElement(by);
		
		element.click();
		
	By by1 = By.xpath("/html/body/div[2]/div[2]/div/header/div/div/nav/ul/li/a");
	
	WebElement element1 =driver.findElement(by1);
	
	element1.click();
	}
	
	public static void main(String[] args) {
		 new LocatorStrategy().verifyTofindWebElementUsingLocatorStrategy();
	}

}
