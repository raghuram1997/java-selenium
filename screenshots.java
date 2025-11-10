package com.mavenpractice;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Base64;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.apache.commons.io.FileUtils;

public class screenshots {

	public static void main(String[] args) throws Exception {
		//kindha manam remotewebdriver kuda use cheyochu, why means, chromedriver coming from remotewebdriver
		//screenshots ki webdriver interface use avvadhu, why means screenshot related methods and classes webdriver instance lo undavu
//		ChromeDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.get("https://www.linkedin.com/jobs/");
		//File
//		File source = driver.getScreenshotAs(OutputType.FILE);
//		File dest = new File("./screenshots/img5.jpg");
//		FileUtils.copyFile(source, dest);
//		System.out.println("screenshots saved successfully");
//		driver.quit();
		
		//Byte array
//		byte[] bytearr =  driver.getScreenshotAs(OutputType.BYTES);
//		File dest = new File("./screenshots/img6.jpg");
//		FileOutputStream fos = new FileOutputStream(dest);
//		fos.write(bytearr);
//		fos.close();
//		System.out.println("screenshots saved successfully");
//		driver.quit();
		
		//base64
//		String base64 = driver.getScreenshotAs(OutputType.BASE64);
//		//base64 anedhi encoded format, so manam kindha decoder tho decode chesam
//		byte[] bytearr = Base64.getDecoder().decode(base64);
//		File dest = new File("./screenshots/img7.jpg");
//		FileOutputStream fos = new FileOutputStream(dest);
//		fos.write(bytearr);
//		fos.close();
//		System.out.println("screenshots saved successfully");
//		driver.quit();
		
		
		//now we can use webdriver interface, with help of takescreenshot reference
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.linkedin.com/jobs/");
		TakesScreenshot takesscreenshot = (TakesScreenshot) driver;
		File source = takesscreenshot.getScreenshotAs(OutputType.FILE);
		File dest = new File("./screenshots/img8.jpg");
		FileUtils.copyFile(source, dest);
		System.out.println("screenshots saved successfully");
		driver.quit();
		

	}

}
