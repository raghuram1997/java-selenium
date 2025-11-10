package com.mavenpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class frames {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.hyrtutorials.com/p/frames-practice.html");
		driver.findElement(By.id("name")).sendKeys("text1");
		Thread.sleep(3000);
		driver.switchTo().frame("frm1");
		Thread.sleep(3000);
		Select course_dd = new Select(driver.findElement(By.id("course")));
		Thread.sleep(3000);
		course_dd.selectByVisibleText("Java");
		Thread.sleep(3000);
		driver.switchTo().defaultContent();
		driver.findElement(By.id("name")).sendKeys("tataaa");
		Thread.sleep(3000);
		driver.switchTo().frame("frm2");
		driver.findElement(By.name("fName")).sendKeys("Hello dude");
		Thread.sleep(3000);
		driver.findElement(By.id("femalerb")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("malerb")).click();
		Thread.sleep(3000);
		driver.switchTo().defaultContent();
		driver.findElement(By.id("name")).clear();
		driver.findElement(By.id("name")).sendKeys("tataaa bye bye");
		driver.switchTo().frame("frm1");
		course_dd.selectByVisibleText("Dot Net");
		
		// TODO Auto-generated method stub

	}

}
