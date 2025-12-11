import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Practice_waitExplicit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		String name="rahulshettyacademy";
		String password="learning";
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.manage().window().maximize();
		// go to the website, login ,on next page add items to the cart
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.findElement(By.id("username")).sendKeys(name);
		driver.findElement(By.cssSelector("#password")).sendKeys(password);
		//driver.findElement(By.cssSelector(".customradio:nth-child(2)")).click();
		//driver.findElement(By.id("okayBtn")).click();
		driver.findElement(By.id("terms")).click();
		driver.findElement(By.id("signInBtn")).click();
		//now use explicit wait and items to the cart
		
	}

}
