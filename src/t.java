import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class t {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		/*
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
		driver.findElement(By.id("autosuggest")).sendKeys("ind");
		Thread.sleep(3000);
		List<WebElement>options=driver.findElements(By.xpath("//li[@class='ui-menu-item']/a"));
		System.out.println(options.size());
		for(WebElement option:options)
		{
			if(option.getText().equalsIgnoreCase("India"))
				
			{
				option.click();
				break;
			}
		}
		System.out.println("Radio buttons");
		System.out.println(driver.findElement(By.id("ctl00_mainContent_view_date2")).isEnabled());
		System.out.println(driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_0")).isSelected());
		Assert.assertTrue(driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_0")).isSelected());
		System.out.println(driver.findElement(By.id("Div1")).getAttribute("style"));
		driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();
		System.out.println(driver.findElement(By.id("Div1")).getAttribute("style"));
		if(driver.findElement(By.id("Div1")).getAttribute("style").contains("1"))
		{
			System.out.println("Is enabled");
			Assert.assertTrue(true);
		
		}
		else
		{
			Assert.assertFalse(true);
		}
		System.out.println(driver.findElements(By.xpath("//input[@type='checkbox']")).size());
		System.out.println(driver.findElement(By.cssSelector("input[name*='IndArm']")).isSelected());
		Assert.assertFalse(driver.findElement(By.cssSelector("input[name*='IndArm']")).isSelected());
		driver.findElement(By.cssSelector("input[name*='IndArm']")).click();
		System.out.println(driver.findElement(By.cssSelector("input[name*='IndArm']")).isSelected());
		Assert.assertTrue(driver.findElement(By.cssSelector("input[name*='IndArm']")).isSelected());
		
		
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		driver.findElement(By.xpath("//a[@value='MAA']")).click();
		// driver.findElement(By.xpath("//a[@value='DEL']")).click();
		// driver.findElement(By.xpath("(//a[@value='DEL'])[2]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='DEL']"))
				.click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("a[class*='ui-state-active']")).click();
		System.out.println(driver.findElement(By.id("ctl00_mainContent_view_date1")).getText());
*/
		//driver.get("https://rahulshettyacademy.com/seleniumPractise");
		/*List<WebElement>product=driver.findElements(By.xpath("//div[@class='product']/h4"));
		System.out.println(product.size());
		for(int i=0;i<product.size();i++)
		{
			String items=product.get(i).getText();
			if(items.contains("Pumpkin"))
			{
				driver.findElements(By.cssSelector("div[class='product-action'] button")).get(i).click();
			}
		}
		driver.quit();*/
		/*
		 String [] products= {"Cucumber","Carrot","Tomato","Banana","Apple","Mango","Water Melon","Cashews","Pomegranate","Strawberry"};
		 List<WebElement>product=driver.findElements(By.xpath("//div[@class='product']/h4"));
			System.out.println(product.size());
			for(int i=0;i<product.size();i++)
			{
				String []items=product.get(i).getText().split("-");
				String formattedItem=items[0].trim();
				List itemNeededlist=Arrays.asList(products);
				if(itemNeededlist.contains(formattedItem))
				{
					driver.findElements(By.cssSelector("div[class='product-action'] button")).get(i).click();
				}
			}
			*/
	/*	driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.findElement(By.cssSelector(".blinkingText")).click();
		System.out.println(driver.getTitle());
		Set<String>window=driver.getWindowHandles();
		Iterator<String>it=window.iterator();
		String parentid=it.next();
		String childid=it.next();
		driver.switchTo().window(childid);
		System.out.println(driver.getTitle());
		String id=driver.findElement(By.cssSelector(".im-para.red a")).getText();
		System.out.println(id);
		driver.switchTo().window(parentid);
		System.out.println(driver.getTitle());
		driver.findElement(By.name("username")).sendKeys(id);
		String pass=driver.findElement(By.cssSelector("b:nth-child(2) i:nth-child(1)")).getText();
	    driver.findElement(By.id("password")).sendKeys(pass);
	    driver.findElement(By.id("terms")).click();
	    driver.findElement(By.cssSelector("#signInBtn")).click();
	    WebDriverWait w=new WebDriverWait(driver,Duration.ofSeconds(3));
	    w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div[class*='alert']")));
	    System.out.println(driver.findElement(By.cssSelector("div[class*='alert']")).getText());
	    driver.quit();*/
		/*
		//link count and properties 
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		System.out.println(driver.findElements(By.tagName("a")).size());
		WebElement footerdriver=driver.findElement(By.id("gf-BIG"));
		System.out.println(footerdriver.findElements(By.tagName("a")).size());
		
		WebElement columndriver=footerdriver.findElement(By.xpath("//table[@class='gf-t']/tbody/tr/td[1]/ul"));
		System.out.println(columndriver.findElements(By.tagName("a")).size());
		
		for(int i=1;i<columndriver.findElements(By.tagName("a")).size();i++)
		{
			String newTab=Keys.chord(Keys.CONTROL,Keys.ENTER);
			columndriver.findElements(By.tagName("a")).get(i).sendKeys(newTab);
			Thread.sleep(2000);
			
		}
		Set<String> windows=driver.getWindowHandles();
		Iterator<String>it=windows.iterator();
		String paqrentId=it.next();
		while(it.hasNext())
          
		{
			driver.switchTo().window(it.next());
			System.out.println(driver.getTitle());
		}
		driver.switchTo().window(paqrentId);
		driver.getCurrentUrl();
		System.out.println(driver.getTitle());
		Thread.sleep(3000);
		driver.quit();
		*/
		/*
		String date="11";
		String month="8";
		String year="2030";
		String[] expectedList = {month,date,year};
		//WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.findElement(By.cssSelector(".react-date-picker__inputGroup")).click();
		driver.findElement(By.cssSelector(".react-calendar__navigation__label")).click();
		driver.findElement(By.cssSelector(".react-calendar__navigation__label")).click();
		driver.findElement(By.xpath("//button[text()='"+year+"']")).click();
		driver.findElements(By.cssSelector(".react-calendar__year-view__months__month")).get(Integer.parseInt(month)-1).click();
		driver.findElement(By.xpath("//abbr[text()='"+date+"']")).click();
		List<WebElement> actualList=driver.findElements(By.cssSelector(".react-date-picker__inputGroup__input"));
		for(int i=0;i<actualList.size();i++)
		{
			System.out.println(actualList.get(i).getAttribute("value"));
			Assert.assertEquals(actualList.get(i).getAttribute("value"), expectedList[i]);
		}
		System.out.println("Congrats! Test passed sucessfully");
		driver.close();
		*/
		//Screenshot
		/*driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,800)");
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File dest=new File("C:\\Sushant\\Selenium\\Screenshots\\screenshot_3.png");
		FileUtils.copyFile(src, dest);
		//FileUtils.copyFile(src, new File("C:\\Sushant\\Selenium\\Screenshots\\scrennshot_2.png"));
		driver.quit();
		*/
		/*
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
	    js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
	    Thread.sleep(2000);
	    String url=driver.findElement(By.cssSelector("a[href*='soapui']")).getAttribute("href");
	    HttpURLConnection conn= (HttpURLConnection) new URL(url).openConnection();
	    conn.setRequestMethod("HEAD");
	    conn.connect();
	    int respCode= conn.getResponseCode();
	    System.out.println(respCode);
	    driver.quit();
	    */
		/*driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
	    js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
	    Thread.sleep(2000);
	    List<WebElement>links=driver.findElements(By.xpath("//li[@class='gf-li']/a"));
	    SoftAssert a=new SoftAssert();
	    for(WebElement link:links)
	    {
	    String url=link.getAttribute("href");
	    HttpURLConnection conn= (HttpURLConnection) new URL(url).openConnection();
	    conn.setRequestMethod("HEAD");
	    conn.connect();
	    int respCode= conn.getResponseCode();
	    System.out.println("The response code for  the link "+link.getText()+" is "+respCode);
	    a.assertTrue(respCode<400, "The link with text "+link.getText()+" is broken with code "+respCode);
	    
	    }
	    a.assertAll();
	    driver.quit();*/
	    //the body shop
		/*driver.manage().window().maximize();
		driver.get("https://test.datanova.no/TheBodyShop");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		System.out.println("Link count on the whole page: "+driver.findElements(By.tagName("a")).size());
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		driver.findElement(By.cssSelector(".fa.fa-times")).click();
		WebElement footerdriver=driver.findElement(By.cssSelector(".footer-section.footer-bg"));
		System.out.println("link count in the footer: "+footerdriver.findElements(By.tagName("a")).size());
		// link counts in the third row
		WebElement columndriver=driver.findElement(By.cssSelector(".footer-blocks-wrap article:nth-child(3) div"));
		System.out.println("Link count in the third column: "+columndriver.findElements(By.tagName("a")).size() );
		// Open all the static link in the footer and get the title
		for(int i=0;i<footerdriver.findElements(By.tagName("a")).size()-6;i++)
		{
			String newTab=Keys.chord(Keys.CONTROL,Keys.ENTER);
			footerdriver.findElements(By.tagName("a")).get(i).sendKeys(newTab);
					
		}*/
		/*Stream.of("Sushant","Kumar","Friday","Shivank","Sonam","Saturday").filter(s->s.endsWith("y")).map(s->s.toUpperCase()).forEach(s->System.out.println(s));
		//print nammes which have first letter as "s" with uppercase and sorted
		List<String> names1=Arrays.asList("Sushant","Kumar","Friday","Shivank","Sonam","Saturday");
		names1.stream().filter(s->s.startsWith("S")).sorted().map(s->s.toUpperCase()).forEach(s->System.out.println(s));*/
		
		//child window handling
		/*driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.findElement(By.cssSelector(".blinkingText")).click();
		System.out.println(driver.getTitle());
		Set<String>windows=driver.getWindowHandles();
		Iterator<String>it=windows.iterator();
		String parentid=it.next();
		String childif=it.next();
		driver.switchTo().window(childif);
		System.out.println(driver.getTitle());*/
		//child windows handling with multiple windows invoke
	/*	driver.get("https://rahulshettyacademy.com/");
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		System.out.println(driver.getTitle());*/
		/*driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		System.out.println(driver.findElements(By.tagName("a")).size());
		JavascriptExecutor js= (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		WebElement footerdriver=driver.findElement(By.cssSelector("#gf-BIG"));
		System.out.println(footerdriver.findElements(By.tagName("a")).size());
		WebElement columndriver=footerdriver.findElement(By.xpath("//table[@class='gf-t']/tbody/tr/td[1]/ul"));
		System.out.println(columndriver.findElements(By.tagName("a")).size());
		
		for(int i=1;i<columndriver.findElements(By.tagName("a")).size();i++)
		{
			String newTab=Keys.chord(Keys.CONTROL,Keys.ENTER);
			columndriver.findElements(By.tagName("a")).get(i).sendKeys(newTab);
		}
		Set<String>windows=driver.getWindowHandles();
		Iterator<String>it=windows.iterator();
		String parentId=it.next();
		while(it.hasNext())
		{
			driver.switchTo().window(it.next());
			System.out.println(driver.getTitle());
		}
	     driver.switchTo().window(parentId);
	 	System.out.println(driver.getTitle());
	 	driver.quit();*/
		//Calendar
		//Table grid and scroller
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,450)");
		Thread.sleep(3000);
		js.executeScript("document.querySelector('.tableFixHead').scrollTop=1000");
		List<WebElement>amount=driver.findElements(By.xpath("//div[@class='tableFixHead'] //td[4]"));
		int sum=0;
		for(int  i=0;i<amount.size();i++)
		{
			int amt=Integer.parseInt(amount.get(i).getText());
			System.out.println(amt);
			sum=sum+amt;
		}
		System.out.println("Sum is "+sum);
		String totamt=driver.findElement(By.cssSelector(".totalAmount")).getText();
		int totalamount=Integer.parseInt(totamt.split(":")[1].trim());
		Assert.assertEquals(sum, totalamount);
		
		//sum of column of other table
		
}
}