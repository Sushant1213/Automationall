import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Assignment3_Synchronization {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//WebDriver driver= new ChromeDriver();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		WebDriver driver = new ChromeDriver(options);

		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		//System.out.println(driver.findElement(By.cssSelector("p b:nth-child(1)")).getText());)
        String userid=driver.findElement(By.cssSelector("p b:nth-child(1)")).getText();
        String password=driver.findElement(By.cssSelector("p b:nth-child(2)")).getText();
        driver.findElement(By.id("username")).sendKeys(userid);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.xpath("//label[@class='customradio'][2] //span[@class='checkmark']")).click();
        WebDriverWait w=new WebDriverWait(driver, Duration.ofSeconds(7));
        w.until(ExpectedConditions.elementToBeClickable(By.id("okayBtn")));
        driver.findElement(By.id("okayBtn")).click();
        WebElement staticDropdown=driver.findElement(By.xpath("//select[@class='form-control']"));
        Select dropdown= new  Select(staticDropdown);
        dropdown.selectByValue("consult");
        driver.findElement(By.id("terms")).click();
        driver.findElement(By.id("signInBtn")).click();
        w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".card-footer button")));
        //driver.switchTo().alert().accept();
       List<WebElement>products= driver.findElements(By.xpath("//div[@class='card-body']/h4"));
       System.out.println(products.size());
       for(int i=0;i<products.size();i++)
       {
    	   driver.findElements(By.cssSelector(".btn.btn-info")).get(i).click();
       }
       driver.findElement(By.xpath("//li[@class='nav-item active']/a")).click();
        

	}

}
