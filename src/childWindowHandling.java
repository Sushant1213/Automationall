import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class childWindowHandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/loginpagePractise/#");
		driver.manage().window().maximize();
		driver.findElement(By.cssSelector(".blinkingText")).click();
		System.out.println(driver.getTitle());
		Set<String> windows= driver.getWindowHandles();
		Iterator<String> it=windows.iterator();
		String parentId=it.next();
		String childID=it.next();
		driver.switchTo().window(childID);
		System.out.println(driver.getTitle());
		String id=driver.findElement(By.cssSelector(".im-para.red a")).getText();
		System.out.println(id);
		System.out.println(driver.findElement(By.cssSelector(".im-para.red")).getText().split("at")[1].trim().split(" ")[0]);
		driver.switchTo().window(parentId);
		System.out.println(driver.getTitle());
		driver.findElement(By.name("username")).sendKeys(id);
		String pass=driver.findElement(By.cssSelector("b:nth-child(2) i:nth-child(1)")).getText();
	    driver.findElement(By.id("password")).sendKeys(pass);
	    driver.findElement(By.id("terms")).click();
	    driver.findElement(By.cssSelector("#signInBtn")).click();
	    WebDriverWait w=new WebDriverWait(driver,Duration.ofSeconds(3));
	    w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div[class*='alert']")));
	    System.out.println(driver.findElement(By.cssSelector("div[class*='alert']")).getText());
	    driver.quit();
		
		


	}

}
