package com.mavenpractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class multiselectDD {

	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
		WebElement ideelement = driver.findElement(By.id("ide"));
		Select idedropdown = new Select(ideelement);
		List<WebElement>idedropdownoptions = idedropdown.getOptions();
		for(WebElement option : idedropdownoptions) {
			System.out.println(option.getText());
		}
		idedropdown.selectByIndex(0);
		Thread.sleep(3000);
		idedropdown.selectByContainsVisibleText("IntelliJ IDEA");
		idedropdown.selectByValue("nb");
		Thread.sleep(3000);
		idedropdown.deselectByIndex(0);
		List<WebElement> selectedoptions = idedropdown.getAllSelectedOptions();
		for(WebElement selectedoption:selectedoptions) {
			System.out.println("final options-" + selectedoption.getText());
		}
	}
}
		
			

		// TODO Auto-generated method stub