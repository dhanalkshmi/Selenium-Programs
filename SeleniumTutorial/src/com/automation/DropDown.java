package com.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/dropdown");
		driver.navigate().refresh();
		driver.manage().window().maximize();
		WebElement ele = driver.findElement(By.xpath("//div[@id='content']/descendant::select"));
		Select s = new Select(ele);
		s.selectByIndex(2);
		// s.selectByValue("1");
		// s.selectByVisibleText("Please select an option");
		String option = s.getFirstSelectedOption().getText();
		System.out.println("Selected option:" + " " + option);

	}

}
