package com.automation;

import java.awt.Window;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollUsingJs {
	public static boolean isAlertPresent(WebDriver driver) {
        try {
            Alert alert = driver.switchTo().alert();
            return true;
        } catch (NoAlertPresentException ex) {
            return false;
        }
    }

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		// driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
		driver.get("https://www.amazon.com/");
		driver.navigate().refresh();
		driver.manage().window().maximize();
		WebElement ele= driver.findElement(By.xpath("//button[text()='Continue shopping']"));
		ele.submit();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,1000);");
		Thread.sleep(3000);
		WebElement ele2= driver.findElement(By.xpath("//img[contains(@alt,'Prime')]"));
		js.executeScript("arguments[0].scrollIntoView();", ele2);
		Thread.sleep(3000);
		js.executeScript("window.scrollBy(0,-2000);");
		if(isAlertPresent(driver)){
		driver.switchTo().alert().dismiss();
		}
		WebElement ele3= driver.findElement(By.xpath("//input[@type='text']"));
	    js.executeScript("arguments[0].value='krishna toys';",ele3);
	    driver.findElement(By.xpath("  //*[@value='Go']")).click();
	
	}

}
