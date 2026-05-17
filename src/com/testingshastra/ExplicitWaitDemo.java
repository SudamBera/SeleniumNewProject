package com.testingshastra;

import java.time.Duration;
import java.util.ArrayList;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class ExplicitWaitDemo {

	public static void main(String[] args) {
		RemoteWebDriver driver = new ChromeDriver();
		driver.get("https://www.testingshastra.com/implicit-wait-demo-assignment/");
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));

		FluentWait wait = new FluentWait(driver);
		wait.withTimeout(Duration.ofSeconds(60));
		wait.pollingEvery(Duration.ofMillis(500));
		wait.withMessage("waited too long. but message didn't apear");
		wait.ignoring(NoSuchElementException.class);
		wait.ignoring(ElementClickInterceptedException.class);

		driver.findElement(By.xpath("//input[@id=\"name\"]")).sendKeys("Sudam");
		WebElement btn1 = driver.findElement(By.xpath("//button[@id=\"btn-1\"]"));
		wait.until(ExpectedConditions.elementToBeClickable(btn1));
		
		try {
			btn1.click();

		} catch (ElementClickInterceptedException e) {

			By closebtn =By.xpath("//button[@class=\"pum-close popmake-close\"]");
			
			driver.findElement(closebtn).click();
			driver.manage().window().maximize();
					btn1.click();
		}
		String text = driver.findElement(By.xpath("//p[@id=\"demo\"]")).getText();
		
		System.out.println(text);
		
	
	}

}
