package com.automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SeleniumDay1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", ".\\driver\\chromedriver.exe");
		// System.setProperty("webdriver.gecko.driver", ".\\driver\\geckodriver.exe");

        //System.out.println(System.getProperty("user.dir"));
		//WebDriver driver = new FirefoxDriver();
		WebDriver driver = new ChromeDriver();
        //driver.get("https://www.facebook.com/");
		driver.navigate().to("https://www.facebook.com/");
		driver.manage().window().maximize();
		//driver.manage().window().setSize(new Dimension(500,300));
		driver.manage().window().setPosition(new Point(200, 100));
		String current = driver.getCurrentUrl();
		System.out.println(driver.getTitle());
		System.out.println(current);
		System.out.println(driver.getPageSource());
		driver.navigate().refresh();
//		WebElement element = driver.findElement(By.id("email"));
//		element.sendKeys("Priya");
//		System.out.println(element.getAttribute("value"));
		WebElement element = driver.findElement(By.xpath("/html/body/div/div/div/div/div/div/div[2]/div/div[1]/form/div/div[1]/input"));
		element.sendKeys("Hello");
		element.getAttribute("value");
		element.clear();
		WebElement ele2 = driver.findElement(By.name("pass"));
		System.out.println(ele2.isEnabled());
		ele2.sendKeys("Priya");
		WebElement e2 = driver.findElement(By.xpath("//h2[contains(text(),'Facebook helps you c')]"));
		System.out.println(e2.getCssValue("color"));
		System.out.println(e2.getCssValue("background-color"));
		System.out.println(e2.getCssValue("font-size"));
		System.out.println(e2.getCssValue("font-style"));
		Dimension size = e2.getSize();
		System.out.println(size.getHeight());
		System.out.println(size.getWidth());
		Point l = e2.getLocation();
		System.out.println(l.getX());
		System.out.println(l.getY());
		System.out.println(e2.isEnabled());
		System.out.println(e2.getText());
		List<WebElement> elements2 = driver.findElements(By.tagName("a"));
		for (WebElement w: elements2) {
			System.out.println(w.getAttribute("href"));
		}
		// driver.findElement(By.linkText("Forgotten password?")).click();
		driver.findElement(By.partialLinkText("word?")).click();
		List<WebElement> elements = driver.findElements(By.tagName("input"));
		System.out.println(elements.size());
		for (WebElement obj : elements) {
			System.out.println(obj);
			System.out.println(obj.getAttribute("name"));
		}
		// driver.findElement(By.name("login")).click();
		// driver.close();
	}

}
