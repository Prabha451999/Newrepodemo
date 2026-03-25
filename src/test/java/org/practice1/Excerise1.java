package org.practice1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Excerise1 
{
	RemoteWebDriver driver;
	@Parameters({"email","pass","browser"})
	@Test()
	public void facebook(String mail, String password, String brow)
	{
		switch (brow) 
		{
		case "ChromeTest":
			driver = new ChromeDriver();
			break;
		case "Firetest":
			driver = new FirefoxDriver();
			break;	

		default:
			System.out.println("Browser Mismatched");
			break;
		}
		driver.get("https://www.facebook.com/");
		driver.findElement(By.id("email")).sendKeys(mail);
		driver.findElement(By.id("pass")).sendKeys(password);
		driver.quit();
	}
//	@Test(dependsOnMethods="facebook")
	public void dummysite()
	{
		driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.findElement(By.id("username")).sendKeys("student");
		driver.findElement(By.id("password")).sendKeys("Password123");
		driver.quit();
	}
	
}
