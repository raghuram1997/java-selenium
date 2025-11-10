package com.mavenpractice;

import java.sql.Driver;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class windows {

	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
		String parentwindowhandle = driver.getWindowHandle();
		System.out.println("parentwindowhandle=" + parentwindowhandle+ driver.getTitle());
		driver.findElement(By.id("newTabBtn")).click();
		Set<String> windowHandles = driver.getWindowHandles();
		for(String windowHandle:windowHandles) {
			if(!windowHandle.equals(parentwindowhandle)) {
		driver.switchTo().window(windowHandle);
		//System.out.println("childwindow" +windowHandle+ driver.getTitle());
		//System.out.println(driver.findElement(By.id("output")).getText());
		driver.findElement(By.id("alertBox")).click();
		System.out.println(driver.switchTo().alert().getText());
		driver.switchTo().alert().accept();
		System.out.println(driver.findElement(By.id("output")).getText());
		Thread.sleep(3000);
		driver.close();
		Thread.sleep(2000);
			}
		}
		driver.switchTo().window(parentwindowhandle);
		driver.findElement(By.id("name")).sendKeys("ahaa ohoo");
		Thread.sleep(3000);
		driver.quit();
	}
}
		
//		//driver.manage().window().maximize();
//		driver.findElement(By.id("firstName")).sendKeys("hello");
//		Thread.sleep(3000);
//		driver.close();
//		}
//		Thread.sleep(3000);
//	}
//	driver.switchTo().window(parentwindowhandle);
//	driver.findElement(By.id("name")).sendKeys("HYR");
//	Thread.sleep(3000);
//		
//		driver.quit();
//}
//}
		// TODO Auto-generated method stub

