package org.practice1;

import org.inputfields.Data;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Excerise2 
{
	WebDriver driver;
	@Test(dataProvider="getData",dataProviderClass=Data.class)
	public void instagram(String data[])
	{
		driver = new ChromeDriver();
		driver.get("https://www.instagram.com/");
		driver.findElement(By.name("username")).sendKeys(data[0]);
		driver.findElement(By.name("password")).sendKeys(data[1]);
		driver.quit();
	}
}
