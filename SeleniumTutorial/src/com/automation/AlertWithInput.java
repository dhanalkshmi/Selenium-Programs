package com.automation;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertWithInput {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("http://demo.automationtesting.in/Alerts.html");
		driver.navigate().refresh();
		driver.manage().window().maximize();
		driver.findElement(By.cssSelector("[href$='ox']")).click();
		driver.findElement(By.xpath("//*[text()='click the button to demonstrate the prompt box ']")).click();
		Alert al2=driver.switchTo().alert();
		al2.sendKeys("Pooja");
		System.out.println(al2.getText());
		Thread.sleep(2000);
		al2.accept();

		
	}

}
