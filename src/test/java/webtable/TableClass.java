package webtable;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TableClass 
{
	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.w3schools.com/html/html_tables.asp");
		driver.manage().window().maximize();
		WebElement table = driver.findElement(By.id("customers"));
		List<WebElement> rows = table.findElements(By.tagName("tr"));
		for(int i=0; i<rows.size()-1; i++)
		{
			List<WebElement> column = rows.get(i).findElements(By.tagName("td"));
			for(int j=i; j<column.size()-1; j++)
			{
				WebElement cell = column.get(j);
				System.out.println(cell.getText());
			}
				
		}
		driver.quit();
	}
}
