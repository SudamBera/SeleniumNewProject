package com.testingshastra;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestingShastraHomePathxpath {

	public void TOFindTestingShastraHomePathxpath() {

		ChromeDriver driver = new ChromeDriver();

		driver.get("https://www.testingshastra.com");

		By by = By.xpath("/html/body/div[2]/div[2]/div/header/div/div/nav/ul/li/a");

		WebElement element = driver.findElement(by);

		element.click();
	}
	
	 public static void main(String[] args) {
		 new  TestingShastraHomePathxpath().TOFindTestingShastraHomePathxpath();
	}

}
