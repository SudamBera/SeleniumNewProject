package AlertWindowPopupsFrame;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindAll;

public class HandlingFrame {
public static void main(String[] args) throws InterruptedException {
	
	RemoteWebDriver  driver = new ChromeDriver();
	
	driver.get("https://www.testingshastra.com/parent-window/");
	
	driver.manage().window().maximize();
	
	driver.findElement(By.xpath("//button[@class=\"pum-close popmake-close\"]")).click();
	
	driver.switchTo().frame(0);
	driver.findElement(By.xpath("//input[@name=\"fname\"]")).sendKeys("Sudam");
	
	driver.switchTo().frame(0);
	driver.findElement(By.xpath("//input[@name=\"lname\"]")).sendKeys("Bera");
	   
	driver.switchTo().parentFrame();
	Thread.sleep(3000);
	
	driver.findElement(By.xpath("//button[@name=\"ok-btn\"]")).click();
	
	String text = driver.findElement(By.xpath("//p[@id=\"demo\"]")).getText();
	
	System.out.println(text);
	
    
}
}
