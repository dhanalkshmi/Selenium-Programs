package com.automation;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicScreenShot {
	

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.navigate().refresh();
		driver.manage().window().maximize();
		new File("image").mkdir();
		try {
		for(int i=0;i<5;i++)
		{
			Thread.sleep(5000);
			TakesScreenshot ts= (TakesScreenshot)driver;
			File source=ts.getScreenshotAs(OutputType.FILE);
			String timestamp=new SimpleDateFormat("YYMMdd_HHMMSS").format(new Date());
			File destination= new File("image\\screenshot_"+timestamp+".png");		
			FileUtils.copyFile(source,destination);
			System.out.println("Screenshot taken"+destination.getAbsolutePath());
		}
		}
		catch(IOException e){
			System.out.println("File not found"+e.getMessage());
		}
	}

}

