package demoGuru;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Login {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.get("https://demo.guru99.com/test/newtours");
		//printing the title and validating the same
		System.out.println(driver.getTitle());
		Assert.assertEquals(driver.getTitle(), "Welcome: Mercury Tours");
		//User loging with wrong credentials
		driver.findElement(By.xpath("//a[text()='SIGN-ON']")).click();
		System.out.println(driver.getTitle());
		driver.findElement(By.cssSelector("input[name='userName']")).sendKeys("Testuser");
		driver.findElement(By.cssSelector("input[type='password']")).sendKeys("123qwe");
		driver.findElement(By.name("submit")).click();
		System.out.println(driver.findElement(By.cssSelector("td[style*='font-family'] span")).getText());
		Assert.assertEquals(driver.findElement(By.cssSelector("td[style*='font-family'] span")).getText(), "Enter your userName and password correct");
	    Thread.sleep(2000);
		//Loging with valid credentials
		String name="Testuser";
		String password="TestPassword";
		driver.findElement(By.xpath("//a[text()='SIGN-ON']")).click();
		driver.findElement(By.cssSelector("input[name='userName']")).sendKeys(name);
		driver.findElement(By.cssSelector("input[type='password']")).sendKeys(password);
		driver.findElement(By.name("submit")).click();
		//Verifying that the user gets logged in sucessfully
		System.out.println(driver.findElement(By.xpath("//table[@width='492']/tbody/tr/td/h3")).getText());
		Assert.assertEquals(driver.findElement(By.xpath("//table[@width='492']/tbody/tr/td/h3")).getText(), "Login Successfully");
		//Signing out
		driver.findElement(By.xpath("//a[text()='SIGN-OFF']")).click();
		//Explict wait
		WebDriverWait b=new WebDriverWait(driver, Duration.ofSeconds(5));
		b.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[text()='SIGN-ON']")));
		System.out.println("Logged out");
		driver.quit();
		
		


	}

}
