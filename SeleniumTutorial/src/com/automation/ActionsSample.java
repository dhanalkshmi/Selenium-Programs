package com.automation;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsSample {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
		driver.get("https://demoqa.com");
	    driver.navigate().refresh();
		driver.manage().window().maximize();
		Actions a=new Actions(driver);
		((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 500)");
		Thread.sleep(500);
	    WebElement ele1 = driver.findElement(By.xpath("//h5[text()='Elements']"));
		a.moveToElement(ele1).perform();
		Thread.sleep(2000);
		ele1.click();
		driver.navigate().to("https://demoqa.com/buttons");
		((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 500)");
		Thread.sleep(500);
		WebElement ele2 = driver.findElement(By.xpath("//button[@id='rightClickBtn']"));
		a.contextClick(ele2).perform();
		Thread.sleep(2000);
		WebElement ele3 = driver.findElement(By.id("doubleClickBtn"));
		a.doubleClick(ele3).perform();
		Thread.sleep(2000);
		driver.navigate().to("https://demoqa.com/slider");
		WebElement ele4 = driver.findElement(By.xpath("//input[@type='range']"));
		a.clickAndHold(ele4).moveByOffset(50, 0).release().perform();
		Thread.sleep(2000);
		 driver.navigate().to("https://demoqa.com/droppable");
		 ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 500)");
		Thread.sleep(500);
		WebElement drag = driver.findElement(By.id("draggable"));
		WebElement drop = driver.findElement(By.id("droppable"));
		a.dragAndDrop(drag, drop).perform();
		 driver.navigate().to("https://demoqa.com/text-box");
		 ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 500)");
			Thread.sleep(500);
		 WebElement ele5 = driver.findElement(By.id("userName"));
		 a.click(ele5);
		 a.sendKeys("Priya");
		 a.sendKeys(Keys.TAB);
		 a.sendKeys("Priya@gmail.com");
		 a.sendKeys(Keys.TAB);
		 a.sendKeys("Saai avenue,Sekar nagar,chennai").perform();
		
	}

}
