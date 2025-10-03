package com.automation;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TypesOfWait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    driver.get("https://the-internet.herokuapp.com/login");
	    driver.navigate().refresh();
		driver.manage().window().maximize();
		driver.findElement(By.id("username")).sendKeys("tomsmith");
		driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
		WebDriverWait wait=new WebDriverWait(driver, 10);
		WebElement until = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));
		until.click();
		Wait<WebDriver> fluentWait = new FluentWait<>(driver);
//		.withTimeout(Duration.ofSeconds(20));
//		.pollingEvery(Duration.ofSeconds(2));
//		.ignoring(NoSuchElementException.class);
		WebElement until2 = fluentWait.until(new Function<WebDriver,WebElement>()
		{

			@Override
			public WebElement apply(WebDriver driver) {
				// TODO Auto-generated method stub
				WebElement message = driver.findElement(By.cssSelector(".flash.success"));
				if(message.isDisplayed())
				{
					return message;
				}
				else
				{
					return null;
				}
			}
			
		});
		System.out.println("Login succesfull"+ until2.getText());
	}

}
