import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Test {
	public static void main(String[] args) throws InterruptedException 
	
		{
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.bribooks.com/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		//driver.findElement(By.xpath("//button[text()='Accept All Cookies']")).click();
		//driver.findElement(By.cssSelector(".login-button")).click();
		// logging in with blank credential
		driver.findElement(By.xpath("//div[@role='button'][3]")).click();
		driver.findElement(By.xpath("//input[@placeholder='Username']/following-sibling::button")).click();
		// logging with invalid credentials
		//driver.findElement(By.xpath("//div[@role='button'][3]")).click();
	    driver.findElement(By.cssSelector("input[placeholder='Username']")).sendKeys("sush36");
	    driver.findElement(By.cssSelector("input[placeholder='Password']")).sendKeys("687b40c732f");
		driver.findElement(By.xpath("//input[@placeholder='Username']/following-sibling::button")).click();
		// logging with valid credentials
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("input[placeholder='Username']")).clear();
	    driver.findElement(By.cssSelector("input[placeholder='Password']")).clear();
	    Thread.sleep(3000);
	    driver.manage().deleteAllCookies();
	    driver.findElement(By.cssSelector("input[placeholder='Username']")).sendKeys("sush3604");
	    String pass="687b40cd9732f";
	    driver.findElement(By.cssSelector("input[placeholder='Password']")).sendKeys(pass);
	    System.out.println(driver.findElement(By.cssSelector("input[placeholder='Password']")).getText());
		driver.findElement(By.xpath("//input[@placeholder='Username']/following-sibling::button")).click();
		driver.findElement(By.xpath("//button[contains(@class, 'text-success') and text()='Accept']\r\n"+ "")).click();
		
		
		// write a book
		driver.findElement(By.cssSelector("button[class*='btn-success']")).click();
		driver.findElement(By.xpath("//img[@alt='Science Fiction']")).click();
		driver.findElement(By.xpath("//img[@alt='Magic']")).click();
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(7000);
		Actions a=new Actions(driver);
		a.moveToElement(driver.findElement(By.xpath("//img[@alt=\'BriBooks close\']"))).doubleClick().build().perform();
		//driver.findElement(By.xpath("//img[@alt=\'BriBooks close\']")).click();
		Thread.sleep(3000);
		//driver.switchTo().alert().accept();
		a.moveToElement(driver.findElement(By.xpath("//div[@id='tinymce105779691']"))).doubleClick().sendKeys("My Automated Book");
	    driver.findElement(By.id("author")).sendKeys("QA Engineer");
	    // Fill other required fields...
	    driver.findElement(By.cssSelector("button.save-book")).click();

	    driver.findElement(By.cssSelector("button.publish")).click();
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    WebElement pubMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
	        By.cssSelector(".publish-success")));
	    Assert.assertTrue(pubMessage.isDisplayed(), "Book published successfully");
	    driver.quit();
		}

}
