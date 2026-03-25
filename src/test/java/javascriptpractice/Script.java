package javascriptpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		JavascriptExecutor js = (JavascriptExecutor)driver;
		driver.get("https://testautomationpractice.blogspot.com/");
		WebElement button = driver.findElement(By.xpath("//button[@id='PopUp']"));
		//js.executeScript("arguments[0].scrollIntoView(true)", button);
//		js.executeScript("arguments[0].scrollIntoView(false)", button);
		js.executeScript("arguments[0].click()",button);
		Thread.sleep(5000);
		driver.quit();


	}

}
