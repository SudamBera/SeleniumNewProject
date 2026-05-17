package AlertWindowPopupsFrame;

import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class handlingWindows {
	public static void windowhandling() throws InterruptedException {
		RemoteWebDriver driver = new FirefoxDriver();
		driver.get("https://www.testingshastra.com/multiple-window-handling-assignment/");
		driver.findElement(By.xpath("//button[@class=\"pum-close popmake-close\"]")).click();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//button[@onclick=\"myFunction()\"]")).click();
		Thread.sleep(8000);
		String parentwindow = driver.getWindowHandle();
		Set<String> handles = driver.getWindowHandles();
		handles.remove(parentwindow);
		for (String handle : handles) {
			driver.switchTo().window(handle);
			driver.findElement(By.xpath("//button[text()=\"Click Me\"]")).click();
			Thread.sleep(3000);
			String msg = driver.findElement(By.xpath("//p[@id=\"demo\"]")).getText();
			System.out.println(msg);
		}
	}

	public static void specifiedWindowHandling() throws InterruptedException {

		RemoteWebDriver driver = new FirefoxDriver();
		driver.get("https://www.testingshastra.com/multiple-window-handling-assignment/");
		Thread.sleep(8000);
		
		driver.findElement(By.xpath("//button[@class=\"pum-close popmake-close\"]")).click();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//button[@onclick=\"myFunction()\"]")).click();
		Thread.sleep(8000);
		String parentwindow = driver.getWindowHandle();
		Set<String> handles = driver.getWindowHandles();
		handles.remove(parentwindow);

		for (String handle : handles) {
			driver.switchTo().window(handle);
			String title = driver.getTitle();

			if (title.contains("Second")) {
				driver.findElement(By.xpath("//button[text()=\"Click Me\"]")).click();
				Thread.sleep(3000);
				String msg = driver.findElement(By.xpath("//p[@id=\"demo\"]")).getText();
				System.out.println(msg);
				
				

			}
		}

	}

	public static void main(String[] args) throws InterruptedException {
		specifiedWindowHandling();
	}
}
