import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.asserts.SoftAssert;

public class softAssertionBrokenlinks {

	public static void main(String[] args) throws InterruptedException, MalformedURLException, IOException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		//Steps
		/*
		1.To get all url's tied up to the link using selenium
		2.Java method will call url's and get the status code
		3.If status code>400 then url is not working and link which is tied to the url is broken	 
		 */
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		Thread.sleep(2000);
		
		List <WebElement>links=driver.findElements(By.xpath("//li[@class='gf-li']/a"));
	    System.out.println(links.size());
	    SoftAssert a=new SoftAssert();
	    for(WebElement link:links)
	    {
	    	String url=link.getAttribute("href");
	    	HttpURLConnection conn=(HttpURLConnection)new URL(url).openConnection();	
	    	conn.setRequestMethod("HEAD");
	    	conn.connect();
	    	int respcode=conn.getResponseCode();
	    	System.out.print("The response code for the "+link.getText()+ " is : ");
	    	System.out.println(respcode);
	    	a.assertTrue(respcode<400, "The link with text "+link.getText()+" is broken with code "+respcode);
	    	
	  	    }
	    a.assertAll();
	    
        // driver.quit();
	    
	}

}
