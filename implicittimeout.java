package com.mavenpractice;

import java.time.Duration;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class implicittimeout {

	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		//implicittimeout default time is 0
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		driver.manage().window().maximize();
		//driver.manage().window().setSize(new Dimension(1000, 1000));
		
		driver.get("https://www.hyrtutorials.com/p/waits-demo.html");
		driver.findElement(By.id("btn1")).click();
		driver.findElement(By.id("txt1")).sendKeys("hello");
		String enteredText = driver.findElement(By.id("txt1")).getAttribute("value");
        System.out.println("Text inside the textbox: " + enteredText);
		
		
		// TODO Auto-generated method stub

	}

}
