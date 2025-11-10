package com.mavenpractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class getthings {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.linkedin.com/feed/");
		String currenturl = driver.getCurrentUrl();
		System.out.print("current url-"+currenturl);
		String Title = driver.getTitle();
		System.out.print("Title-"+Title);
		String pagesource = driver.getPageSource();
		System.out.print("pagesource-"+pagesource);
		driver.quit();
		
		
		// TODO Auto-generated method stub

	}

}
