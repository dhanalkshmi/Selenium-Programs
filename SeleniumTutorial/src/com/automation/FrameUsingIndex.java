package com.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameUsingIndex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/nested_frames");
		driver.navigate().refresh();
		driver.manage().window().maximize();
		driver.switchTo().frame(0);
		driver.switchTo().frame(2);
		String text = driver.findElement(By.tagName("body")).getText();
		System.out.println("Right Frame Text:"+text);
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		String text2 = driver.findElement(By.id("content")).getText();
		System.out.println("Middle Frame Text:"+text2);
		driver.switchTo().parentFrame();
		driver.switchTo().frame(0);
		String text3=driver.findElement(By.tagName("body")).getText();
		System.out.println("Left Frame Text:"+text3);
		driver.switchTo().defaultContent();
		driver.switchTo().frame(1);
		String text4=driver.findElement(By.tagName("body")).getText();
		System.out.println("Bottom Frame Text:"+text4);
		driver.switchTo().defaultContent();
		driver.switchTo().frame(0);
		driver.switchTo().frame(0);
		String text5=driver.findElement(By.tagName("body")).getText();
		System.out.println("Left Frame Text:"+text5);
	}

}
