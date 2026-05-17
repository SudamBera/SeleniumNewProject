package com.testingshastra;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpathFuctionDemo {

	public static void main(String[] args) throws InterruptedException {
		
	

		ChromeDriver driver = new ChromeDriver();

		driver.get(
				"https://accounts.google.com/signup/v2/createaccount?theme=glif&flowName=GlifWebSignIn&flowEntry=SignUp");

		// By by = By.xpath("//div[@aria-label=\"Wed Oct 04 2023\"]");

		// WebElement element = driver.findElement(by);

		// element.click();

		driver.findElement(By.xpath("//input[@class=\"whsOnd zHQkBf\"]")).sendKeys("Sudam");

		driver.findElement(By.xpath("//input[@aria-label=\"Surname (optional)\"]")).sendKeys("bera");
		
		Thread.sleep(1000);

		driver.findElement(By.xpath("//span[@class=\"VfPpkd-vQzf8d\"]")).click();

	}

}
		
	


