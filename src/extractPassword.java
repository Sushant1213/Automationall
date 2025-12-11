import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class extractPassword {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		// extractPassword pass = new extractPassword();
		// String password = pass.extractedPassword(driver);
		String name = "Sushant";
		String password = extractedPassword(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		//driver.get("https://rahulshettyacademy.com/locatorspractice/");
		//System.out.println(driver.getCurrentUrl());
		driver.findElement(By.cssSelector("#inputUsername")).sendKeys(name);
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(password);
		driver.findElement(By.id("chkboxTwo")).click();
		driver.findElement(By.cssSelector(".submit.signInBtn")).click();
		Thread.sleep(2000);
		System.out.println(driver.findElement(By.tagName("p")).getText());
		driver.findElement(By.cssSelector("[class='logout-btn']")).click();
		driver.quit();
	}

	public static String extractedPassword(WebDriver driver) throws InterruptedException {
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
		System.out.println(driver.findElement(By.cssSelector(".infoMsg")).getText());
		String arr = driver.findElement(By.cssSelector(".infoMsg")).getText();
		// driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[1]")).click();
		// (parent child using attributes)
		String[] pass = arr.split("'");
		String extractedpass = pass[1].split("'")[0];
		System.out.println(extractedpass);
		driver.findElement(By.xpath("//button[text()='Go to Login']")).click();
		return extractedpass;

	}
}
