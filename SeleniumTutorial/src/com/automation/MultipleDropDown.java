package com.automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultipleDropDown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://letcode.in/dropdowns");
		driver.navigate().refresh();
		driver.manage().window().maximize();
		WebElement el= driver.findElement(By.xpath("//select[@id='superheros']"));
		Select s =new Select(el);
		if(s.isMultiple())
		{
			s.selectByIndex(2);
			s.selectByValue("bt");
			s.selectByVisibleText("Ant-Man");
		}
		s.deselectByIndex(2);
		List<WebElement> allSelectedOptions = s.getAllSelectedOptions();
		for (WebElement webElement : allSelectedOptions) {
			System.out.println("All selected options"+" "+webElement.getText());
		}
		List<WebElement> options = s.getOptions();
		for (WebElement webElement : options) {
			System.out.println("Get all the options"+" "+webElement.getText());
		}
			
			
		
	}

}
