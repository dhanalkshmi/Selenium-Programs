package com.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameSample {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/nested_frames");
		driver.navigate().refresh();
		driver.manage().window().maximize();
		driver.switchTo().frame("frame-top");
		driver.switchTo().frame("frame-right");
		String text = driver.findElement(By.tagName("body")).getText();
		System.out.println("Right Frame Text:"+text);
		driver.switchTo().parentFrame();
		driver.switchTo().frame("frame-middle");
		String text2 = driver.findElement(By.id("content")).getText();
		System.out.println("Middle Frame Text:"+text2);
		driver.switchTo().parentFrame();
		driver.switchTo().frame("frame-left");
		String text3=driver.findElement(By.tagName("body")).getText();
		System.out.println("Left Frame Text:"+text3);
		driver.switchTo().defaultContent();
		driver.switchTo().frame("frame-bottom");
		String text4=driver.findElement(By.tagName("body")).getText();
		System.out.println("Bottom Frame Text:"+text4);
		driver.switchTo().defaultContent();
		driver.switchTo().frame("frame-top");
		driver.switchTo().frame("frame-left");
		String text5=driver.findElement(By.tagName("body")).getText();
		System.out.println("Left Frame Text:"+text5);
	}
}
