package AlertWindowPopupsFrame;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class handlingAlerts {

	public static void main(String[] args) throws InterruptedException {
		
		RemoteWebDriver driver = new ChromeDriver();
		
		 driver.get("https://www.testingshastra.com/simple-alert/");
		 driver.findElement(By.xpath("class=\"pum-close popmake-close\"")).click();
		
		  driver.manage().window().maximize();
		
		Thread.sleep(3000);
			driver.findElement(By.xpath("//input[@id=\"user\"]")).sendKeys("sudam");
				Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@class=\"card-btn two bold-font\"]")).click();
		Alert alert = driver.switchTo().alert();
        String msg = alert.getText();
		 System.out.println(msg);
		 
		 alert.accept();
		 
		 
		
	}
	
}
