package demoGuru;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Registration {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.get("https://demo.guru99.com/test/newtours");
		//printing the title and validating the same
		System.out.println(driver.getTitle());
		Assert.assertEquals(driver.getTitle(), "Welcome: Mercury Tours");
		System.out.println(driver.getCurrentUrl());
		//User registartion
		String name="Testuser";
		String password="TestPassword";
		driver.findElement(By.xpath("//td[@class='mouseOut'] //a[@href='register.php']")).click();
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		//Scrolling 
		JavascriptExecutor js= (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,200)");
		driver.findElement(By.xpath("//input[@name='firstName']")).sendKeys("Test");
		driver.findElement(By.name("lastName")).sendKeys("user");
		driver.findElement(By.cssSelector("input[name='phone']")).sendKeys("00001234");
		driver.findElement(By.id("userName")).sendKeys("Testuserxyz123@gmail.com");
		driver.findElement(By.xpath("//input[@name='address1']")).sendKeys("DlF park cybercity");
		driver.findElement(By.xpath("//input[@name='city']")).sendKeys("Chennai");
		driver.findElement(By.xpath("//input[@name='state']")).sendKeys("Chennai");
		driver.findElement(By.xpath("//input[@name='postalCode']")).sendKeys("600005");
		WebElement staticDropdown=driver.findElement(By.xpath("//select[@name='country']"));
		Select dropdown = new Select(staticDropdown);
		dropdown.selectByValue("INDIA");
		System.out.println(dropdown.getFirstSelectedOption().getText());
		driver.findElement(By.id("email")).sendKeys(name);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(password);
		driver.findElement(By.xpath("//input[@name='confirmPassword']")).sendKeys(password);
		driver.findElement(By.xpath("//input[@name='submit']")).click();
	    System.out.println(driver.findElement(By.cssSelector("tbody tr td:nth-child(2) p:nth-child(2)")).getText());
	    driver.findElement(By.xpath("//a[@href='login.php']")).click();
		driver.quit();

	}

}
