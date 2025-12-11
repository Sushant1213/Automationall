
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Testproduct {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		String discount="rahulshettyacademy";
		// By searching one item at a time and adding to the cart-------------------------
		/*------------------------
		driver.findElement(By.cssSelector(".search-keyword")).sendKeys("Potato");
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@class='product-action']/button")).click();
		driver.findElement(By.cssSelector(".search-keyword")).clear();
		driver.findElement(By.cssSelector(".search-keyword")).sendKeys("Tomato");
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@class='product-action']/button")).click();
		driver.findElement(By.xpath("//a[@class='cart-icon']/img")).click();
		driver.findElement(By.xpath("//div[@class='action-block'] //button[@type='button']")).click();
		----------------------------*/
		// By entering a list of item in the searchbox one by one and then completing the purchase ----------------------------------
		/*------------------------------------------------------------------------------------
		String [] products= {"Cucumber","Carrot","Tomato","Banana","Apple","Mango","Water Melon","Cashews","Pomegranate","Strawberry"};
		for (int i=0;i<products.length;i++)
		{
			driver.findElement(By.cssSelector(".search-keyword")).sendKeys(products[i]);
			Thread.sleep(2000);
			driver.findElement(By.xpath("//div[@class='product-action']/button")).click();
			driver.findElement(By.cssSelector(".search-keyword")).clear();
			
			
		}
		driver.findElement(By.xpath("//a[@class='cart-icon']/img")).click();
		//driver.findElement(By.xpath("//div[@class='action-block'] //button[@type='button']")).click();
		driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();
		//Verify the items added to the cart
		//table[@id='productCartTables']/tbody/tr/td[2]
		List<WebElement> cartItems=driver.findElements(By.xpath("//table[@id='productCartTables']/tbody/tr/td[2]"));
		System.out.println("Items added in the cart: ");
		for (int i=0;i<cartItems.size();i++)
		{
			//System.out.println(cartItems.get(i).getText());
			String[] name=cartItems.get(i).getText().split("-");

			String formattedName=name[0].trim();
			System.out.println(formattedName);
	
		}
		System.out.println("No of items added in the cart : "+cartItems.size());
		//Applying promo code and getting the sucess message
		driver.findElement(By.cssSelector(".promoCode")).sendKeys(discount);
		driver.findElement(By.cssSelector(".promoBtn")).click();
		WebDriverWait w=new WebDriverWait(driver,Duration.ofSeconds(10));
		w.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".promoInfo")));
		System.out.println(driver.findElement(By.cssSelector(".promoInfo")).getText());
		//placing the order 
		driver.findElement(By.xpath("//div[contains(@style,'text-align')]/button")).click();
		WebElement staticDropdown=driver.findElement(By.xpath("//div[contains(@style,('width: 360px;'))]/select"));
		Select dropdown=new Select(staticDropdown);
		dropdown.selectByVisibleText("India");
		//Validating the error recived on completing the purchase without selecting the terms and condition check box
		System.out.println("Is the terms and condition check box selected : "+driver.findElement(By.cssSelector(".chkAgree")).isSelected());
		Assert.assertFalse(driver.findElement(By.cssSelector(".chkAgree")).isSelected());
		driver.findElement(By.xpath("//span[@class='errorAlert']/following-sibling::button")).click();
		System.out.println(driver.findElement(By.xpath("//span[@class='errorAlert']/b")).getText());
		Assert.assertEquals(driver.findElement(By.xpath("//span[@class='errorAlert']/b")).getText(), "Please accept Terms & Conditions - Required");
		// Now selecting the check box and completing the order
		driver.findElement(By.cssSelector(".chkAgree")).click();
		System.out.println("Is the terms and condition check box selected : "+ driver.findElement(By.cssSelector(".chkAgree")).isSelected());
		Assert.assertTrue(driver.findElement(By.cssSelector(".chkAgree")).isSelected());
		driver.findElement(By.xpath("//span[@class='errorAlert']/following-sibling::button")).click();
		Thread.sleep(1000);
		System.out.println(driver.findElement(By.xpath("//span[@style='color:green;font-size:25px']")).getText());
		WebDriverWait b=new WebDriverWait(driver, Duration.ofSeconds(5));
		b.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".search-keyword")));
		driver.quit();
		-------------------------------------------------------------------------------------------*/
		// By searching for a list of item using array list and adding the items to cart and completing the purchase----------------------------------------------------------------
		/*
		String [] ItemsNeeded= {"Cucumber","Carrot","Tomato","Banana","Apple","Mango","Water Melon","Cashews","Pomegranate","Strawberry","Walnuts"};
		System.out.println(driver.findElements(By.cssSelector("h4.product-name")).size());
		List<WebElement> products=driver.findElements(By.cssSelector("h4.product-name"));
		int j=0;
		for(int i=0;i<products.size();i++)
		{
			String [] name=products.get(i).getText().split("-");
			String formattedname=name[0].trim();
			//create an array list
			List ItemsNeededList=Arrays.asList(ItemsNeeded);
			if(ItemsNeededList.contains(formattedname))
			{
				j++;
				driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
				System.out.println(formattedname);
				if(j==ItemsNeeded.length)
				{
					break;
				}
			}
			
		}
		driver.findElement(By.xpath("//a[@class='cart-icon']/img")).click();
		driver.findElement(By.xpath("//div[@class='action-block'] //button[@type='button']")).click();
		//Verify the items added to the cart
		//table[@id='productCartTables']/tbody/tr/td[2]
		List<WebElement> cartItems=driver.findElements(By.xpath("//table[@id='productCartTables']/tbody/tr/td[2]"));
		System.out.println("Items added in the cart: ");
		for (int i=0;i<cartItems.size();i++)
		{
			//System.out.println(cartItems.get(i).getText());
			String[] name=cartItems.get(i).getText().split("-");

			String formattedName=name[0].trim();
			System.out.println(formattedName);
	
		}
		System.out.println("No of items added in the cart : "+cartItems.size());
		//Applying promo code and getting the sucess message
		driver.findElement(By.cssSelector(".promoCode")).sendKeys(discount);
		driver.findElement(By.cssSelector(".promoBtn")).click();
		WebDriverWait w=new WebDriverWait(driver,Duration.ofSeconds(10));
		w.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".promoInfo")));
		System.out.println(driver.findElement(By.cssSelector(".promoInfo")).getText());
		//placing the order 
		driver.findElement(By.xpath("//div[contains(@style,'text-align')]/button")).click();
		WebElement staticDropdown=driver.findElement(By.xpath("//div[contains(@style,('width: 360px;'))]/select"));
		Select dropdown=new Select(staticDropdown);
		dropdown.selectByVisibleText("India");
		//Validating the error recived on completing the purchase without selecting the terms and condition check box
		System.out.println("Is the terms and condition check box selected : "+driver.findElement(By.cssSelector(".chkAgree")).isSelected());
		Assert.assertFalse(driver.findElement(By.cssSelector(".chkAgree")).isSelected());
		driver.findElement(By.xpath("//span[@class='errorAlert']/following-sibling::button")).click();
		System.out.println(driver.findElement(By.xpath("//span[@class='errorAlert']/b")).getText());
		Assert.assertEquals(driver.findElement(By.xpath("//span[@class='errorAlert']/b")).getText(), "Please accept Terms & Conditions - Required");
		// Now selecting the check box and completing the order
		driver.findElement(By.cssSelector(".chkAgree")).click();
		System.out.println("Is the terms and condition check box selected : "+ driver.findElement(By.cssSelector(".chkAgree")).isSelected());
		Assert.assertTrue(driver.findElement(By.cssSelector(".chkAgree")).isSelected());
		driver.findElement(By.xpath("//span[@class='errorAlert']/following-sibling::button")).click();
		Thread.sleep(1000);
		System.out.println(driver.findElement(By.xpath("//span[@style='color:green;font-size:25px']")).getText());
		WebDriverWait b=new WebDriverWait(driver, Duration.ofSeconds(5));
		b.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".search-keyword")));
		driver.quit();
		*/
		// By creating methods and using the array list-----------------------------------------------------------------
		///*
		String [] ItemsNeeded= {"Cucumber","Carrot","Tomato","Banana","Apple","Mango","Water Melon","Cashews","Pomegranate","Strawberry","Walnuts"};
		addItems(driver, ItemsNeeded);
		driver.findElement(By.xpath("//a[@class='cart-icon']/img")).click();
		driver.findElement(By.xpath("//div[@class='action-block'] //button[@type='button']")).click();
		//Verify the items added to the cart
		//table[@id='productCartTables']/tbody/tr/td[2]
		List<WebElement> cartItems=driver.findElements(By.xpath("//table[@id='productCartTables']/tbody/tr/td[2]"));
		System.out.printf("\n"+"Items added in the cart: ");
		for (int i=0;i<cartItems.size();i++)
		{
			//System.out.println(cartItems.get(i).getText());
			String[] name=cartItems.get(i).getText().split("-");

			String formattedName=name[0].trim();
			System.out.printf(formattedName+",");
	
		}
		System.out.println("\n"+"No of items added in the cart : "+cartItems.size());
		//Applying promo code and getting the sucess message
		driver.findElement(By.cssSelector(".promoCode")).sendKeys(discount);
		driver.findElement(By.cssSelector(".promoBtn")).click();
		WebDriverWait w=new WebDriverWait(driver,Duration.ofSeconds(10));
		w.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".promoInfo")));
		System.out.println(driver.findElement(By.cssSelector(".promoInfo")).getText());
		//placing the order 
		driver.findElement(By.xpath("//div[contains(@style,'text-align')]/button")).click();
		WebElement staticDropdown=driver.findElement(By.xpath("//div[contains(@style,('width: 360px;'))]/select"));
		Select dropdown=new Select(staticDropdown);
		dropdown.selectByVisibleText("India");
		//Validating the error recived on completing the purchase without selecting the terms and condition check box
		System.out.println("Is the terms and condition check box selected : "+driver.findElement(By.cssSelector(".chkAgree")).isSelected());
		Assert.assertFalse(driver.findElement(By.cssSelector(".chkAgree")).isSelected());
		driver.findElement(By.xpath("//span[@class='errorAlert']/following-sibling::button")).click();
		System.out.println(driver.findElement(By.xpath("//span[@class='errorAlert']/b")).getText());
		Assert.assertEquals(driver.findElement(By.xpath("//span[@class='errorAlert']/b")).getText(), "Please accept Terms & Conditions - Required");
		// Now selecting the check box and completing the order
		driver.findElement(By.cssSelector(".chkAgree")).click();
		System.out.println("Is the terms and condition check box selected : "+ driver.findElement(By.cssSelector(".chkAgree")).isSelected());
		Assert.assertTrue(driver.findElement(By.cssSelector(".chkAgree")).isSelected());
		driver.findElement(By.xpath("//span[@class='errorAlert']/following-sibling::button")).click();
		Thread.sleep(1000);
		System.out.println(driver.findElement(By.xpath("//span[@style='color:green;font-size:25px']")).getText());
		WebDriverWait b=new WebDriverWait(driver, Duration.ofSeconds(5));
		b.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".search-keyword")));
		driver.quit();
		
		
		
		
		

	}
	
	public static void addItems(WebDriver driver,String []ItemsNeeded)
	{
		int j=0;
		System.out.println("Total quantity of items on the webshop: "+ driver.findElements(By.cssSelector("h4.product-name")).size());
		System.out.printf("Getting all the items from the webshop in the formatted form : ");
		List<WebElement> products=driver.findElements(By.cssSelector("h4.product-name"));
		for(int i=0;i<products.size();i++)
		{
			
			String[] name=products.get(i).getText().split("-");
			String formattedname=name[0].trim();
			List ItemsNeededList=Arrays.asList(ItemsNeeded);
			if(ItemsNeededList.contains(formattedname))
			{j++;
				driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
				System.out.printf(formattedname+",");
				if(j==ItemsNeeded.length)
				{
					break;
				}
			}
		}
		
		//*/
	}

}
