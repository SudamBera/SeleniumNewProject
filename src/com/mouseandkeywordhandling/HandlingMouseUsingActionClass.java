package com.mouseandkeywordhandling;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class HandlingMouseUsingActionClass {

	public static void handlinMouseUsingactionClass() {
		RemoteWebDriver driver = new ChromeDriver();
 driver.get("https://www.myntra.com/");
 
 driver.manage().window().maximize();
 
 Actions act = new Actions(driver);
 
 
  WebElement kid = driver.findElement(By.xpath("//div[@class=\"desktop-navLink\"]/a[@href=\"/shop/kids\"]"));
 
 
  act.click(kid);
  
  act.perform();
	}

	public static void main(String[] args) {
handlinMouseUsingactionClass();
	}

}
