import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class actions {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.meesho.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		driver.manage().window().maximize();
		Actions a=new Actions(driver);
		
		// right click
		a.moveToElement(driver.findElement(By.cssSelector("img[alt='Meesho Logo']"))).contextClick().build().perform();
		Thread.sleep(2000);
		// performing keyboard intercations
		a.moveToElement(driver.findElement(By.xpath("//input[@type='text']"))).click().keyDown(Keys.SHIFT).sendKeys("Facepack").keyDown(Keys.ENTER).build().perform();
		// Mouse hover
		Thread.sleep(2000);
		a.moveToElement(driver.findElement(By.xpath("/html/body/div/div[2]/div[1]/div/div[3]/div[1]/span"))).build().perform();
		// Double clicking
		//a.moveToElement(driver.findElement(By.xpath("//input[@type='text']"))).click().keyDown(Keys.SHIFT).sendKeys("Facepack").doubleClick().build().perform();
		Thread.sleep(2000);
		
		
		driver.quit();
		
		
		
	}

}
