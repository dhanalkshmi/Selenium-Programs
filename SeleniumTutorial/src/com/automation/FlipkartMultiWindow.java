package com.automation;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FlipkartMultiWindow {

	public static void main(String[] args) throws AWTException {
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
		Actions a = new Actions(driver);
		// Robot r = new Robot();
		String windowHandle = driver.getWindowHandle();
		WebElement ele1 = driver.findElement(By.xpath("//img[@alt='Fashion']/ancestor::a"));
		a.keyDown(Keys.CONTROL).click(ele1).keyUp(Keys.CONTROL).perform();
//		a.contextClick(ele1).perform();
//		r.keyPress(KeyEvent.VK_DOWN);
//		r.keyRelease(KeyEvent.VK_DOWN);
//		r.keyPress(KeyEvent.VK_ENTER);
//		r.keyRelease(KeyEvent.VK_ENTER);
		WebElement ele2 = driver.findElement(By.xpath("//img[@alt='Home & Kitchen']/ancestor::a"));
		a.keyDown(Keys.CONTROL).click(ele2).keyUp(Keys.CONTROL).perform();
//		a.contextClick(ele2).perform();
//		r.keyPress(KeyEvent.VK_DOWN);
//		r.keyRelease(KeyEvent.VK_DOWN);
//		r.keyPress(KeyEvent.VK_ENTER);
//		r.keyRelease(KeyEvent.VK_ENTER);
		Set<String> multiWin = driver.getWindowHandles();
		ArrayList<String> mw = new ArrayList<>(multiWin);
		for (String wins : mw) {
			driver.switchTo().window(wins);
			System.out.println("Window title"+driver.getTitle());
			String currentUrl = driver.getCurrentUrl();
			if (currentUrl.contains("home-kitchen")) {
				System.out.println("Switched to Home & kitchen Tab");
				WebElement searchBox = w.until(ExpectedConditions.visibilityOfElementLocated(By.name("q")));
				searchBox.sendKeys("Poori maker", Keys.ENTER);
			}
		}
	}

}
