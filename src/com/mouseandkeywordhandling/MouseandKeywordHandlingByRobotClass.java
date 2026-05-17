package com.mouseandkeywordhandling;

import java.awt.AWTException;
import java.awt.Rectangle;
import java.awt.RenderingHints.Key;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.imageio.stream.ImageOutputStream;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class MouseandKeywordHandlingByRobotClass {

	private static final BufferedImage File = null;


	public static void keywordhandlingusingrobotclass() throws InterruptedException, AWTException {

		RemoteWebDriver driver = new ChromeDriver();
		driver.get("https://www.myntra.com");
		Thread.sleep(3000);
		Robot robo = new Robot();
		robo.keyPress(KeyEvent.VK_F12);
		robo.keyRelease(KeyEvent.VK_F12);
		
		
	}

	public static void handlingMouseUsingRobot() throws AWTException {

		RemoteWebDriver driver = new ChromeDriver();
		driver.get("https://www.myntra.com");
		driver.manage().window().maximize();

		Robot robo = new Robot();

		robo.mouseMove(293, 150);
		
		
	}
	
	  public  static <File> void createScreenCapturingUsingRobot() throws AWTException {
		  Robot robo = new Robot();
		  
		  Rectangle rect = new Rectangle();
		  
		   rect.setSize(1920, 1080);
		  
		 BufferedImage img = robo.createScreenCapture(rect);
		 
		 String filepath ="image.png";
		 
		try {
			File outputImageFile = (File) new java.io.File(filepath);
		
		 
		  ImageIO.write(img, "PNG", (ImageOutputStream) outputImageFile);
		  
		  System.out.println("Image saved to:" + filepath);
	    }catch(IOException e) {
	    	e.printStackTrace();
	    }
	    }
		 
	
	public static void main(String[] args) throws InterruptedException, AWTException {
		createScreenCapturingUsingRobot();
	}
}	
	
