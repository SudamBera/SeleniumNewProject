package com.handlingdropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.Select;

public class handlingdropDownmethods {

	public static void main(String[] args) {
		
RemoteWebDriver driver = new ChromeDriver();

 driver.get("https://www.testingshastra.com/");
 
  driver.manage().window().maximize();
 
  WebElement list =driver.findElement(By.xpath("//select[@name=\"input_4\"]"));
  
  driver.findElement(By.xpath("//button[@class=\"pum-close popmake-close\"]")).click();

Select select = new Select(list);

    select.selectByVisibleText("Java Full Stack Development");
    select.selectByIndex(1);
    
    select.getAllSelectedOptions();
    
	}

}
