package com.automation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ChromeSettings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		ChromeOptions opt=new ChromeOptions();
		opt.addArguments("--start-maximized");
		opt.addArguments("--incognito");
		opt.addArguments("--disable-notifications");
		opt.addArguments("--disable-popup-blocking");
		opt.addArguments("--headless");
	    WebDriver driver = new ChromeDriver(opt);
		driver.get("https://www.facebook.com/");
		String title = driver.getTitle();
		System.out.println(title);

	}

}
