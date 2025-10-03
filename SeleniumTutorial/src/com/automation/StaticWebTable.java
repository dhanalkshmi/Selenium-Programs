package com.automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticWebTable {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.w3schools.com/html/html_tables.asp");
		driver.manage().window().maximize();
		// WebElement cell =
		// driver.findElement(By.xpath("//table[@id='customers']/tbody[1]/tr[3]/td[1]"));
		// System.out.println("single cell value:"+cell.getText());
		List<WebElement> header = driver.findElements(By.xpath("//table[@id='customers']/tbody/tr[1]/th"));
		for (WebElement sr : header) {
			System.out.print(sr.getText() + "|");
		}
		int contactColumnIndex = -1;
		for (int i = 0; i < header.size(); i++) {
			if (header.get(i).getText().equalsIgnoreCase("Contact")) {
				contactColumnIndex = i + 1; // XPath indices start from 1
				break;
			}
		}

		if (contactColumnIndex == -1) {
			System.out.println("Contact column not found!");
			driver.quit();
			return;
		}

		// Step 2: Extract data from the Contact column
		List<WebElement> contactCells = driver
				.findElements(By.xpath("//table[@id='customers']/tbody/tr/td[" + contactColumnIndex + "]"));

		System.out.println("Contact Column Data:");
		for (WebElement cell : contactCells) {
			System.out.println(cell.getText());
		}
		int countryindex = -1;
		for (int i = 0; i < header.size(); i++) {
			if(header.get(i).getText().equalsIgnoreCase("Country"))
			{
			countryindex = i + 1;
			break;
		}
		}
		if (countryindex == -1) {
			System.out.println("No country column found");
			driver.quit();
			return;
		}
		List<WebElement> countryCells= driver.findElements(By.xpath("//table[@id='customers']/tbody/tr/td["+ countryindex+ "]"));
		System.out.println("Country column data:");
		for (WebElement country : countryCells) {
			System.out.println(country.getText());
		}
		
	}

}
