package com.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelector {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.navigate().refresh();
		driver.manage().window().maximize();
		WebElement element = driver.findElement(By.cssSelector("input#email"));
		element.sendKeys("Hai");
		WebElement e2 = driver.findElement(By.cssSelector("[id='pass']"));
		e2.sendKeys("Password");
		WebElement e4 = driver.findElement(By.cssSelector("[alt*='ace']"));
		System.out.println(e4.getAttribute("alt"));
		Thread.sleep(2000);
		//driver.findElement(By.cssSelector("	[type^='sub']")).submit();
		driver.findElement(By.cssSelector(" [href$='facebook_login&next']")).click();

	}

}
