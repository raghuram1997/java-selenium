package com.mavenpractice;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class pageloadtimeout {

	public static void main(String[] args)  throws Exception {
		WebDriver driver = new ChromeDriver();
		//it means, the webpage should load in specified time i.e,.5 seconds otherwise it throws an error
		//default time is 300 secs
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
		driver.manage().window().maximize();
		//this shows whats the present actual timetaken to load of below webpage
		Instant Starttime = Instant.now();
		System.out.println(Starttime.toString());
		driver.get("https://www.linkedin.com/feed/");
		Instant EndTime = Instant.now();
		System.out.println(EndTime.toString());
		Duration duration = Duration.between(Starttime, EndTime);
		System.out.println("pageloadtime:" + duration.toSeconds()+ "seconds");
		System.out.println(driver.getTitle());
		driver.quit();
		
		// TODO Auto-generated method stub

	}

}
