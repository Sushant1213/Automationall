import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class practice {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		  WebDriver driver=new ChromeDriver();
		     driver.manage().window().maximize();
		     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		     driver.get("https://rahulshettyacademy.com/angularpractice/");
		     driver.findElement(By.cssSelector("input[name='name']")).sendKeys("Sushant");
		     driver.findElement(By.cssSelector("input[name='email']")).sendKeys("sushant.kumar");
		     driver.findElement(By.id("exampleInputPassword1")).sendKeys("kumar");
		     driver.findElement(By.id("exampleCheck1")).click();
		     WebElement staticDropdown=driver.findElement(By.id("exampleFormControlSelect1"));
		     Select dropdown=new Select(staticDropdown);
		     dropdown.selectByVisibleText("Female");
		     driver.findElement(By.id("inlineRadio1")).click();
		     driver.findElement(By.cssSelector("input[name='bday']")).sendKeys("12.12.2001");
		     driver.findElement(By.cssSelector("input[type='submit']")).click();
		     System.out.println(driver.findElement(By.cssSelector("div[class*='alert-success']")).getText());

		     
		     
	}

}
