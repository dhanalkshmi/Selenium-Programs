package com.automation;

import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FlipkartDemoUsingJs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		WebDriverWait w = new WebDriverWait(driver, 10);
		driver.get("https://www.flipkart.com/");
		driver.navigate().refresh();
		driver.manage().window().maximize();
		try {
			WebElement el = w
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'✕')]")));
			el.click();
		} catch (Exception e) {
			System.out.println("Button not found");
		}
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement ele1 = driver.findElement(By.xpath("//img[@alt='Fashion']/ancestor::a"));
		String fashionUrl = ele1.getAttribute("href");
		js.executeScript("window.open(arguments[0],'_blank');", fashionUrl);
		WebElement ele2 = driver.findElement(By.xpath("//img[@alt='Home & Kitchen']/ancestor::a"));
		String kitchenUrl = ele2.getAttribute("href");
		js.executeScript("window.open(arguments[0],'_blank');", kitchenUrl);
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		Set<String> multiWin = driver.getWindowHandles();
		ArrayList<String> mw = new ArrayList<>(multiWin);
		for (String wins : mw) {
			driver.switchTo().window(wins);
			System.out.println("Window title" + driver.getTitle());
			String currentUrl = driver.getCurrentUrl();
			if (currentUrl.contains("home") || currentUrl.contains("home-kitchen")) {
				System.out.println("Switched to Home & kitchen Tab");
				try {
					WebElement searchBox = w.until(ExpectedConditions.visibilityOfElementLocated(By.name("q")));
					searchBox.sendKeys("Poori maker", Keys.ENTER);
				} catch (Exception e) {
					System.out.println("Search box not found");
				}
			}
		}
	}

}
