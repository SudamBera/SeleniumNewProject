package com.testingshastra;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import dev.failsafe.internal.util.Durations;
public class ImplicitwaitDemo {
	
	public static void implicitDemo()  {

		RemoteWebDriver driver = new FirefoxDriver();
		driver.get("https://www.testingshastra.com/implicit-wait-demo-assignment/");

		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(200));

		driver.findElement(By.xpath("//button[@class=\"pum-close popmake-close\"]")).click();
		

		driver.findElement(By.xpath("//input[@placeholder=\"Enter your name\"]")).sendKeys("Sudam");
		
		 //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(600));
		
	
		driver.findElement(By.xpath("//button[@id=\"btn-1\"]")).click();

	}

	public static void main(String[] args)  {
		
			implicitDemo();
		
	}

}
