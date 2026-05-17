package com.testingshastra;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativexpathDemo {
	
	public void TOFindTestingShastraHomePathxpath() {

		ChromeDriver driver = new ChromeDriver();

		driver.get("https://www.testingshastra.com");

		By by = By.xpath("//li[@id=\"menu-item-19064\"]");

		WebElement element = driver.findElement(by);

		element.click();
	}
	
	 public static void main(String[] args) {
		 new RelativexpathDemo().TOFindTestingShastraHomePathxpath();
	}

}
