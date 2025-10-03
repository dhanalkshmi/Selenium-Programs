package com.automation;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AmazonProject {
	public static void main(String[] args) throws AWTException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, 10);
		driver.get("https://www.amazon.com/");
		driver.manage().window().maximize();
		WebElement ele = driver.findElement(By.xpath("//button[text()='Continue shopping']"));
		ele.submit();
		Robot r = new Robot();
		try {
			WebElement disMis = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@data-action-type='DISMISS']")));
			disMis.click();
		} catch (Exception e) {
			System.out.println("Popup not displayed or already handled");
		}
		WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
		searchBox.sendKeys("Poori Maker");
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		wait.until(ExpectedConditions
				.presenceOfElementLocated(By.cssSelector("div[data-component-type='s-search-result']")));
		List<WebElement> results = driver.findElements(By.xpath("//img[@class='s-image']/ancestor::a"));

		// Click the first one
		if (!results.isEmpty()) {
			results.get(0).click();
		} else {
			System.out.println("No search results found.");
			return;
		}
		Set<String> windowHandle = driver.getWindowHandles();
		for (String winHan : windowHandle) {
			driver.switchTo().window(winHan);

		}
		WebElement addToCartButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("add-to-cart-button")));
		addToCartButton.click();
		driver.findElement(By.id("nav-cart")).click();
		driver.findElement(By.cssSelector("[data-action='a-stepper-decrement']")).click();
	}

}
