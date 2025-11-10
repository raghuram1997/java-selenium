package com.mavenpractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class testlibrary {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.youtube.com/watch?v=otlk2fzR_T4&list=PLacgMXFs7kl_7BbV1p_KqDYM65Zm4L_HU&index=5");
		driver.quit();
		// TODO Auto-generated method stub

	}

}
