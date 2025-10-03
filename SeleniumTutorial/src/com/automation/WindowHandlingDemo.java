package com.automation;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandlingDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/browser-windows");
		driver.navigate().refresh();
		driver.manage().window().maximize();
		String windowHandle = driver.getWindowHandle();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,1000);");
		WebElement element = driver.findElement(By.id("windowButton"));
		element.click();
		driver.findElement(By.id("tabButton")).click();
		Set<String> windowHandles = driver.getWindowHandles();
		for (String allWindow : windowHandles) {
			if (!allWindow.equals(windowHandle)) {
				driver.switchTo().window(allWindow);
				String title = driver.getTitle();
				System.out.println("New window Title" + (title.isEmpty() ? "[No Title]" : title));
				try {
					String text = driver.findElement(By.id("sampleHeading")).getText();
					System.out.println("Content:" + text);
				} catch (Exception e) {
					System.out.println("No heading present");
				}
			}
		}
		for (String all : windowHandles) {
			if (!all.equals(windowHandle)) {
				driver.switchTo().window(all);
				driver.close();
			}
		}

		driver.switchTo().window(windowHandle);
	}
}
