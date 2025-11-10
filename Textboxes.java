package com.mavenpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Textboxes {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://github.com/login");
		WebElement username = driver.findElement(By.id("login_field"));
		if(username.isDisplayed()) {
		if(username.isEnabled()) {
		username.sendKeys("myhub");
		String EnteredText = username.getAttribute("value");//for printing value in console
		System.out.println(EnteredText);
		Thread.sleep(3000);
		username.clear();
		driver.quit();
	}
	else
		System.err.println("username textbox not enabled");
		
		// TODO Auto-generated method stub

	}
	else
		System.err.println("username textbox not displayed");
	}
	
}
