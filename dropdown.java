package com.mavenpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class dropdown {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
		WebElement courseelement = driver.findElement(By.id("course"));
		Select coursenamedropdown = new Select(courseelement);
		coursenamedropdown.selectByIndex(1);
		coursenamedropdown.selectByValue("python");
		//coursenamedropdown.selectByVisibleText("Javascript");
		String selectedone = coursenamedropdown.getFirstSelectedOption().getText();
		System.out.println("selected visible text" +selectedone);
		driver.close();
		// TODO Auto-generated method stub

	}

}
