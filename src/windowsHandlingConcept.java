
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class windowsHandlingConcept {

	public static void main(String[] args) throws InterruptedException, MalformedURLException, IOException {
		// TODO Auto-generated method stub
		
		// MultipleTabsandWindowInvoke--------------------------------------------
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		/*
		driver.get("https://rahulshettyacademy.com/");
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		System.out.println(driver.getCurrentUrl());
		Set<String> windows=driver.getWindowHandles();
	    Iterator<String> it=windows.iterator();
	    String parentid=it.next();
	    String childid=it.next();
	    driver.switchTo().window(parentid);
	    System.out.println("Switching to the parent url: "+driver.getCurrentUrl());
		String course=driver.findElements(By.cssSelector("a[href*='https://courses.rahulshettyacademy.com/p']")).get(1).getText();
	    System.out.println(course);
	    driver.switchTo().window(childid);
	    System.out.println("Switching the the child url: "+driver.getCurrentUrl());
		driver.findElement(By.cssSelector("[name='name']")).sendKeys(course);
		Thread.sleep(2000);
		//driver.close();
		driver.quit();
		*/
		// Child window handling-------------------------------------------------
		/*
		driver.get("https://rahulshettyacademy.com/loginpagePractise/#");
		driver.findElement(By.cssSelector(".blinkingText")).click();
		System.out.println(driver.getCurrentUrl());
		Set<String>windows=driver.getWindowHandles();
		Iterator<String>it=windows.iterator();
		String parentid=it.next();
		String childid=it.next();
		driver.switchTo().window(childid);
		System.out.println(driver.getCurrentUrl());
		String mail=driver.findElement(By.cssSelector(".im-para.red")).getText();
		System.out.println(mail);
		//String email=mail.split("@")[1].split(" ")[0].trim();
		String email=mail.split("@")[1].split(".com")[0].trim();
		System.out.println(email);
		driver.switchTo().window(parentid);
		System.out.println(driver.getCurrentUrl());
		driver.findElement(By.id("username")).sendKeys(email);
		String pass=driver.findElement(By.xpath("//p[@class='text-center text-white']/b[2]")).getText();
		System.out.println(pass);
		driver.findElement(By.id("password")).sendKeys(pass);
		driver.findElement(By.xpath("//input[@value='user']")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("okayBtn")).click();
		WebElement statdropdown=driver.findElement(By.cssSelector(".form-control:nth-child(1)"));
		Select dropdown=new Select(statdropdown);
		dropdown.selectByIndex(1);
		driver.findElement(By.id("terms")).click();
		driver.findElement(By.id("signInBtn")).click();
		WebDriverWait w= new WebDriverWait(driver, Duration.ofSeconds(3));
		//w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div[class*='alert']")));
		//System.out.println(driver.findElement(By.cssSelector("div[class*='alert']")).getText());
		w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".nav-item.active")));
		driver.quit();
		*/
		//Calendar handling---------------------------------------------------------------
		/*
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
        String date="12";
        String month="5";
        //String month1="May";
        String year ="2027";
        String [] expectedDate= {month,date,year};
        driver.findElement(By.cssSelector(".react-date-picker__inputGroup__day")).click();
        for (int i=0;i<2;i++)
        {
        driver.findElement(By.cssSelector(".react-calendar__navigation__label__labelText--from")).click();
        }
        driver.findElement(By.xpath("//button[text()='"+year+"']")).click();
        //abbr[aria-label*='May']
        //driver.findElement(By.cssSelector("abbr[aria-label*='"+month1+"']")).click();
        driver.findElements(By.cssSelector(".react-calendar__year-view__months__month")).get(Integer.parseInt(month)-1).click();
        driver.findElement(By.xpath("//abbr[text()='"+date+"']")).click();
         List<WebElement> actualDate=driver.findElements(By.cssSelector(".react-date-picker__inputGroup__input"));
         for(int i=0;i<actualDate.size();i++)
         {
        	 System.out.print(actualDate.get(i).getAttribute("value"));
        	 System.out.print("/");
        	 Assert.assertEquals(actualDate.get(i).getAttribute("value"), expectedDate[i]);
         }
         driver.quit();
         */
         // Link count and properties---------------------------------------------------------------
		/*
		driver.get("https://rahulshettyacademy.com/AutomationPractice");
	    JavascriptExecutor js=(JavascriptExecutor)driver;
	    js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
	    System.out.println("Link count on the whole page: "+driver.findElements(By.tagName("a")).size());
	    // count of links in the footer section
		WebElement footerdriver=driver.findElement(By.id("gf-BIG"));
		System.out.println("Link count in the footer section: "+footerdriver.findElements(By.tagName("a")).size());
		// count of links in the first columnof the footer section
		WebElement columndriver=footerdriver.findElement(By.xpath("//table[@class='gf-t']/tbody/tr/td[1]/ul"));
		System.out.println("Link count in the first column of the footer section: "+columndriver.findElements(By.tagName("a")).size());
     	//Click on the each link on the first column of footer
		for (int i=1;i<columndriver.findElements(By.tagName("a")).size();i++)
		{
			String newTab=Keys.chord(Keys.CONTROL,Keys.ENTER);
			columndriver.findElements(By.tagName("a")).get(i).sendKeys(newTab);
			
		}
		
		Set<String>tab=driver.getWindowHandles();
		Iterator<String>it=tab.iterator();
		String parentid=it.next();
		while(it.hasNext())
		{
			driver.switchTo().window(it.next());
			System.out.println(driver.getTitle());
		}
		
		driver.switchTo().window(parentid);
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		driver.quit();
	*/
		// Scrolling-----------------------------------------------------------
		/*
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,450)");
		// Scrolling the table
		js.executeScript("document.querySelector('.tableFixHead').scrollBy(0,5000)");
		//Handling table grids in webpage
		List<WebElement> tableValues=driver.findElements(By.cssSelector(".tableFixHead td:nth-child(4)"));
		int sum1=0;
		System.out.print("For table related to job position: ");
		for(int i=0;i<tableValues.size();i++)
		{
			System.out.print(tableValues.get(i).getText());
			System.out.printf(",");
			int tableSum=Integer.parseInt(tableValues.get(i).getText());
			sum1=sum1+tableSum;
			
		}
		System.out.println("\n"+"sum is: "+sum1);
		String total=driver.findElement(By.cssSelector(".totalAmount")).getText();
		System.out.println(total);
		int totalAmount=Integer.parseInt(total.split(": ")[1].trim());
		System.out.println(totalAmount);
		Assert.assertEquals(sum1,totalAmount);
				
		//.table-display td:nth-child(3) sum of another table
		System.out.print("For table related to instructor: ");
		List<WebElement> table2=driver.findElements(By.cssSelector(".table-display td:nth-child(3)"));
		int sum2=0;
		for(int i=0;i<table2.size();i++)
		{
			System.out.print(table2.get(i).getText());
			System.out.printf(",");
			int table2sum=Integer.parseInt(table2.get(i).getText());
			sum2=sum2+table2sum;
		}
		
		System.out.println("\n"+"Sum for table2 is : "+sum2);
			
		driver.quit();
		*/
		
	    //Broken links----------------------------------------------
		/*
		driver.get("https://rahulshettyacademy.com/AutomationPractice");
	    JavascriptExecutor js=(JavascriptExecutor)driver;
	    js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
	    List<WebElement> links =driver.findElements(By.cssSelector("li[class='gf-li'] a"));
		System.out.println(links.size());
		SoftAssert a=new SoftAssert();
		for(WebElement link :links)
			
		{
			String url=link.getAttribute("Href");
			HttpURLConnection conn = (HttpURLConnection)new URL(url).openConnection();
			conn.setRequestMethod("HEAD");
			conn.connect();
			int respcode=conn.getResponseCode();
			System.out.println("The response code for "+link.getText() + " is :"+respcode);
			a.assertTrue(respcode<400, "The link with text "+link.getText()+ " is broken with response code : "+ respcode);
			
		}
		a.assertAll();
		driver.quit();
		*/

	}

}
