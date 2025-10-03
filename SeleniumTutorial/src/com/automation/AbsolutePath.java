package com.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AbsolutePath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          System.setProperty("webdriver.chrome.driver", ".\\driver\\chromedriver.exe");
          WebDriver driver=new ChromeDriver();
          driver.get("https://www.facebook.com/");
          driver.navigate().refresh();
          driver.manage().window().maximize();
          WebElement element = driver.findElement(By.xpath("/html/body/div/div/div/div/div/div/div[2]/div/div[1]/form/div/div[1]/input"));
          element.sendKeys("Hello");
          WebElement element2 = driver.findElement(By.xpath("/html/body/div/div/div/div/div/div/div[2]/div/div/form/div/div[2]/div/input"));
          element2.sendKeys("password");
          WebElement element3 = driver.findElement(By.xpath("/html/body/div/div/div/div/div/div/div[2]/div/div/form/div[2]/button"));
          element3.submit();
	}

}
