package com.automation;

import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DynamicTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.worldometers.info/coronavirus/");
		driver.manage().window().maximize();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a country");
		String country = sc.nextLine().trim();
		try {
			WebDriverWait wait = new WebDriverWait(driver, 10);
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("main_table_countries_today")));
			String xpath = "//table[@id='main_table_countries_today']//tbody[1]//tr[td[contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '"
					+ country.toLowerCase() + "')]]/td[8]";
			WebElement populationCell = driver.findElement(By.xpath(xpath));
			String population = populationCell.getText();
			System.out.println("Population of " + country + " is: " + population);
		} catch (Exception e) {
			System.out.println("Could not find data for country: " + country);
			System.out.println("Error: " + e.getMessage());
		}
	}

}
