import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class productEndtoend {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		driver.manage().window().maximize();
		String [] itemsNeeded=  {"Cucumber","Carrot","Tomato","Banana","Apple","Mango","Water Melon","Cashews","Pomegranate","Strawberry"};
		productEndtoend method=new productEndtoend();
		method.AddItem(driver, itemsNeeded);
		//AddItem(driver,itemsNeeded);
        driver.findElement(By.xpath("//img[@alt='Cart']")).click();
		
		driver.findElement(By.xpath("//div[@class='action-block']/button")).click();
       // Thread.sleep(1000);

		driver.findElement(By.cssSelector("[placeholder='Enter promo code']")).sendKeys("rahulshettyacademy");
		driver.findElement(By.className("promoBtn")).click();
		// Scrolling down
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,250)", "");
		// Explicit wait
		WebDriverWait w= new WebDriverWait(driver,Duration.ofSeconds(5));
		w.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".promoInfo")));// now it will wait for 5 seconds before thrwoing any exception , meanwhile it will search for the text and once the text is found it will move to the next steps
		
		System.out.println(driver.findElement(By.cssSelector(".promoInfo")).getText());
		driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/div/div/button")).click();
		WebElement StaticDropdown=driver.findElement(By.xpath("//div/select"));
		Select dropdown=new Select(StaticDropdown);
		dropdown.selectByValue("India");
		driver.findElement(By.className("chkAgree")).click();
		System.out.println(driver.findElement(By.className("chkAgree")).isSelected());
		Assert.assertTrue(driver.findElement(By.className("chkAgree")).isSelected());
		driver.findElement(By.xpath("//div/button")).click();
	    System.out.println(driver.findElement(By.cssSelector("span[style='color:green;font-size:25px']")).getText());
	    WebDriverWait b=new WebDriverWait(driver,Duration.ofSeconds(5));
	    b.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".search-keyword")));
		driver.quit();
		
		


	}
	
	public    void AddItem (WebDriver driver,String [] itemsNeeded)
	{
		System.out.println(driver.findElements(By.cssSelector(".product-name")).size());
		
		int j=0;

		List<WebElement> products=driver.findElements(By.cssSelector("h4.product-name"));

		for(int i=0;i<products.size();i++)

		{

		//Brocolli - 1 Kg

		//Brocolli,    1 kg

		String[] name=products.get(i).getText().split("-");

		String formattedName=name[0].trim();
		

		//format it to get actual vegetable name

		//convert array into array list for easy search

		//  check whether name you extracted is present in arrayList or not-

		List itemsNeededList = Arrays.asList(itemsNeeded);

		if(itemsNeededList.contains(formattedName))

		{

		j++;

		//click on Add to cart

		driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();

		if(j==itemsNeeded.length)

		{

		break;

		}

		}

		}
		
	}
}



