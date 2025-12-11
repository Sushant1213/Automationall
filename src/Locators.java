import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Locators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
     WebDriver driver=new ChromeDriver();
     String name="Sushant";
     String password="kumar";
     driver.manage().window().maximize();
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
     driver.get("https://rahulshettyacademy.com/locatorspractice/");
     System.out.println(driver.getCurrentUrl());
     driver.findElement(By.cssSelector("#inputUsername")).sendKeys(name);
     driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(password);
     driver.findElement(By.id("chkboxTwo")).click();
     driver.findElement(By.cssSelector(".submit.signInBtn")).click();
     System.out.println(driver.findElement(By.cssSelector(".error")).getText());
     driver.findElement(By.linkText("Forgot your password?")).click();
     driver.findElement(By.cssSelector("input[placeholder='Name']")).sendKeys(name);
     driver.findElement(By.xpath("//input[@type='text'][2]")).sendKeys("abc@gmail.com");
     // parent child traverse using tags
     driver.findElement(By.xpath("//form/input[2]")).clear();
     //form input[placeholder='Email']-- css
     driver.findElement(By.cssSelector("form input:nth-child(3)")).sendKeys("sushant@gmail.com");
     driver.findElement(By.cssSelector("input[type='text']:nth-child(4)")).sendKeys("9080706050");
     Thread.sleep(2000);
     driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
     System.out.println(driver.findElement(By.cssSelector(".infoMsg")).getText());
     String arr=driver.findElement(By.cssSelector(".infoMsg")).getText();
     //driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[1]")).click(); (parent child using attributes)
     String[]pass=arr.split("'");
     String extractedpass=pass[1].split("'")[0];
     System.out.println(extractedpass);
     Thread.sleep(2000);
     //button[text()='Go to Login'] -- Using button text
    // driver.findElement(By.cssSelector(".go-to-login-btn")).click();
     driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[1]")).click();
     Thread.sleep(2000);
     driver.findElement(By.cssSelector("#inputUsername")).sendKeys(name);
     driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(extractedpass);
     driver.findElement(By.cssSelector(".submit.signInBtn")).click();
     Thread.sleep(2000);
     System.out.println(driver.findElement(By.tagName("p")).getText());
     Assert.assertEquals(driver.findElement(By.tagName("p")).getText(), "You are successfully logged in.");
     Assert.assertEquals(driver.findElement(By.xpath("//div/h2")).getText(), "Hello "+name+",");
     driver.findElement(By.cssSelector("[class='logout-btn']")).click();//button[text()='Log Out']
     driver.quit();
	}

}
