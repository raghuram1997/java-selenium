package com.mavenpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class properties {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://github.com/login");
		//System.out.println(driver.findElement(By.name("commit")).getAttribute("type"));
		//WebElement usernametxt = driver.findElement(By.id("login_field"));
		//usernametxt.sendKeys("test@123");
		//System.out.println(usernametxt.getAttribute("value"));
		//System.out.println(driver.findElement(By.xpath("//input[@id = 'login_field']/preceding-sibling::label")).getText());
		System.out.println(driver.findElement(By.name("commit")).getCssValue("background-color"));
		driver.quit();
		// TODO Auto-generated method stub

	}

}
