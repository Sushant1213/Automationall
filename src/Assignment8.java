import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment8 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//Autocomplete dropdown assignment
		WebDriver driver =new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		driver.findElement(By.id("autocomplete")).sendKeys("ind");
		Thread.sleep(3000);
		List<WebElement>options=driver.findElements(By.xpath("//li[@class='ui-menu-item']/div"));
		System.out.println(options.size());
		for(WebElement option:options)
		{
			if(option.getText().equalsIgnoreCase("India"))
				
			{
				option.click();
				break;
			}
		}
		
	   System.out.println(driver.findElement(By.id("autocomplete")).getAttribute("value")); 
       driver.quit();
	       
	}

}
