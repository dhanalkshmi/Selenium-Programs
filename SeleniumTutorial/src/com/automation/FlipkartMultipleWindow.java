package com.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FlipkartMultipleWindow {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, 10);
	        Actions actions = new Actions(driver);

	        driver.manage().window().maximize();
	        driver.get("https://www.flipkart.com");

	        // Close login popup
	        try {
	            WebElement closeBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//button[contains(text(),'✕')]")));
	            closeBtn.click();
	        } catch (Exception e) {
	            System.out.println("Login popup not found");
	        }

	        // Wait for the Home & Kitchen category to appear and click it
	        try {
	            WebElement homeKitchen = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//div[text()='Home & Kitchen']/ancestor::a")));
	            homeKitchen.click();
	        } catch (Exception e) {
	            System.out.println("Home & Kitchen link not found");
	            driver.quit();
	            return;
	        }

	        // Wait for the page to load and find the search box
	        try {
	            WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("q")));
	            searchBox.sendKeys("Poori maker", Keys.ENTER);
	        } catch (Exception e) {
	            System.out.println("Search box not found on Home & Kitchen page");
	        }

	        // Optional: wait and close
	        try {
	            Thread.sleep(5000); // just to see the result
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }

	        driver.quit();
	    }
	}


