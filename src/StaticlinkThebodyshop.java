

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
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.asserts.SoftAssert;

public class StaticlinkThebodyshop {

	public static void main(String[] args) throws InterruptedException, MalformedURLException, IOException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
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
		}
		
		Set<String>tabs=driver.getWindowHandles();
		Iterator<String> it=tabs.iterator();
		String parentid=it.next();
		while(it.hasNext())
		{
			driver.switchTo().window(it.next());
			System.out.println(driver.getTitle());
		}
		driver.switchTo().window(parentid);
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		
		
		List<WebElement> links =driver.findElements(By.xpath("//div[@class='footer-vertical-entry']/a"));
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
		
		
		
		
		
	}

	

}
