package com.mavenpractice;

import java.util.Set;

//import javax.xml.datatype.Duration;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Explicitwaittimeout {

	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://m.facebook.com/login/");
		String parentwindow = driver.getWindowHandle();
		Thread.sleep(5000);
		driver.findElement(By.linkText("Create new account")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(0));
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("lastname")));
	        driver.findElement(By.name("lastname")).sendKeys("dimili");
	        System.out.println("Last name entered successfully!");

	        // Optionally quit
	        driver.quit();
	    }
		
		// TODO Auto-generated method stub

	}
