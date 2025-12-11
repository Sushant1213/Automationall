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
import org.testng.Assert;

public class Brokenlinks {

	public static void main(String[] args) throws MalformedURLException, IOException, InterruptedException {
		// TODO Auto-generated method stub
		
		//Strategy to automate broken links
		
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
				/*
				String url=driver.findElement(By.cssSelector("[href*='brokenlink']")).getAttribute("href");
				String text=driver.findElement(By.cssSelector("[href*='brokenlink']")).getText();
				//----Open connection method to identify to identify status code of the link
				HttpURLConnection conn=(HttpURLConnection)new URL(url).openConnection();
				conn.setRequestMethod("HEAD");
				conn.connect();
				int respcode=conn.getResponseCode();
				System.out.print("Status code for the "+text+" is: ");
				System.out.println(respcode);
				driver.quit();*/
			    List <WebElement>links=driver.findElements(By.xpath("//li[@class='gf-li']/a"));
			    System.out.println(links.size());
			    for(WebElement link:links)
			    {
			    	String url=link.getAttribute("href");
			    	HttpURLConnection conn=(HttpURLConnection)new URL(url).openConnection();	
			    	conn.setRequestMethod("HEAD");
			    	conn.connect();
			    	int respcode=conn.getResponseCode();
			    	System.out.print("The response code for the "+link.getText()+ " is : ");
			    	System.out.println(respcode);
			    	
			    	if(respcode>=400)
			    	{
			    		System.out.println("The response code for the "+link.getText()+ " is broken with status code : "+respcode);
			    		//Assert.assertTrue(false);
			    		//this will throw the error when it founds the broken link and stops the execution
						// To get all the links to be checked and then find in last which link is broken we have to use soft assertion
			    	}
			    }
			    
                 driver.quit();

	}

}
