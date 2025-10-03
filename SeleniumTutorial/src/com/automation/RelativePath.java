package com.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativePath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.setProperty("webdriver.chrome.driver",".\\\\driver\\\\chromedriver.exe");
WebDriver driver=new ChromeDriver();
driver.navigate().to("https://www.facebook.com/");
driver.manage().window().maximize();
driver.navigate().refresh();
WebElement element = driver.findElement(By.xpath("//input[@id='email']"));     //ctrl+2+l
element.sendKeys("Hai");
//WebElement element2 = driver.findElement(By.xpath("//input[contains(@placeholder,'Pass')]"));     //ctrl+2+l
//element2.sendKeys("Hello");
WebElement ele = driver.findElement(By.xpath("//div[@id='passContainer']/child::input"));     //ctrl+2+l
ele.sendKeys("Hello");
WebElement element3 = driver.findElement(By.xpath("//h2[contains(text(),'Facebook')]"));
System.out.println(element3.getText());
WebElement element4 = driver.findElement(By.xpath("//h2[text()='Facebook helps you connect and share with the people in your life.']"));
System.out.println(element4.getText());
WebElement element5 = driver.findElement(By.xpath("//button[starts-with(@name,'lo')]"));
element5.submit();
//div[@id='pageFooterChildren']/child::ul/li/following-sibling::li[3]
//div[@id='pageFooterChildren']/child::ul/li/following-sibling::li[3]/preceding-sibling::li[2]
//form[@data-testid='royal_login_form']/ancestor::div[2]
//form[@data-testid='royal_login_form']/div/descendant::div[3]
//div[contains(normalize-space(),'space in beginning and')]
//div[normalize-space(text()='')]
	}

}
