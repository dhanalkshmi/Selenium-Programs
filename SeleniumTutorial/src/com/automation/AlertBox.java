package com.automation;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AlertBox {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
	    WebDriverWait wait = new WebDriverWait(driver,5000);
		driver.get("http://demo.automationtesting.in/Alerts.html");
		driver.navigate().refresh();
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//button[contains(text(),'display')]")).click();
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		System.out.println(alert.getText());
		alert.accept();
		driver.findElement(By.xpath("//a[@href='#CancelTab']")).click();
		WebElement second = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(text(),'click the button to display a confirm box ')]")
        ));
		second.click();
		Alert alert1 = wait.until(ExpectedConditions.alertIsPresent());
		System.out.println(alert1.getText());
		alert1.dismiss();
		
	}

}
