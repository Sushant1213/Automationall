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

public class productWebsite {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		// manually entering one item at a time in the search box and then adding them to the cart
		/*
		 driver.findElement(By.cssSelector("input[type='search']")).sendKeys("Cucumber");
		 Thread.sleep(2000);
		 driver.findElement(By.xpath("//div[@class='product-action']/button")).click();
		 driver.findElement(By.cssSelector("input[type='search']")).clear();
		 driver.findElement(By.cssSelector("input[type='search']")).sendKeys("carr");
		 Thread.sleep(2000);
		 driver.findElement(By.xpath("//div[@class='product-action']/button")).click();
		 driver.findElement(By.xpath("//img[@alt='Cart']")).click();
		 driver.findElement(By.xpath("//div[@class='action-block']/button")).click();
	     driver.quit();
		*/
		 
		// Scanning each item from the webshop list and then adding the required array with the help of array list
		/*
		 List<WebElement>product=driver.findElements(By.cssSelector("h4.product-name")); 
		 for(int i=0;i<product.size();i++) 
		 { 
		 String item=product.get(i).getText();
		  if(item.contains("Pumpkin")) {
		 driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
		 break;
		 } }
		 
	*/
		/*
		
		 String [] products= {"Cucumber","Carrot","Tomato","Banana","Apple","Mango","Water Melon","Cashews","Pomegranate","Strawberry"};
		 List<WebElement>product=driver.findElements(By.cssSelector("h4.product-name")); 
		 for(int i=0;i<product.size();i++) 
		 { 
		String [] item=product.get(i).getText().split("-");
			String formattedName=item[0].trim();
		 List itemNeededList=Arrays.asList(products); 
		  if(itemNeededList.contains(formattedName)) {
		 driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
		 
		 } } 
		 driver.findElement(By.xpath("//img[@alt='Cart']")).click();
		 driver.findElement(By.xpath("//div[@class='action-block']/button")).click();
		 
		 */
		//Entering a list of items in the searchbox  at a time from the array and then completing the purchase
		/*
		  String [] items= {"Cucumber","Carrot","Tomato","Banana","Apple","Mango","Water Melon","Cashews","Pomegranate","Strawberry"};
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		
		
		for(int i=0;i<items.length;i++)
		{
			
			driver.findElement(By.cssSelector("input[type='search']")).sendKeys(items[i]);
			Thread.sleep(1000);
			driver.findElement(By.xpath("//div[@class='product-action']/button")).click();
			driver.findElement(By.cssSelector("input[type='search']")).clear();
			
		}
		
		driver.findElement(By.xpath("//img[@alt='Cart']")).click();
		
		driver.findElement(By.xpath("//div[@class='action-block']/button")).click();
		
		driver.findElement(By.cssSelector("[placeholder='Enter promo code']")).sendKeys("rahulshettyacademy");
		driver.findElement(By.className("promoBtn")).click();
		// Scrolling down
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,250)");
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
		
		
		*/

	}

}
