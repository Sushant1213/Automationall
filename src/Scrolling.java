import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Scrolling {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,550)");
		Thread.sleep(2000);
		//Scroll to  bottom
		//js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		//Scrolling the table
		js.executeScript("document.querySelector(\".tableFixHead\").scrollTop=5000");
		driver.findElement(By.cssSelector(".tableFixHead td:nth-child(4)"));
		//Handling table grids in webpage
		List <WebElement> amount=driver.findElements(By.cssSelector(".tableFixHead td:nth-child(4)"));
		int sum=0;
		for (int i=0;i<amount.size();i++)
		{
			System.out.println(Integer.parseInt(amount.get(i).getText()));
			sum=sum +Integer.parseInt(amount.get(i).getText());
		}
		System.out.print("The sum of the above numbers is:");
		System.out.println(sum);
		
		//verifying the sum
		System.out.println(driver.findElement(By.cssSelector(".totalAmount")).getText());
		String totalsum=driver.findElement(By.cssSelector(".totalAmount")).getText().split(":")[1].trim();
		int total=Integer.parseInt(totalsum);
		Assert.assertEquals(sum, total);
		if(total==sum)
		{
			System.out.println("Sum is equal");
			driver.quit();
		}
		

	}

}
