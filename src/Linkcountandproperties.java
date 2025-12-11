import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Linkcountandproperties {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		//Counts of link on page
		System.out.println(driver.findElements(By.tagName("a")).size());
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		//Counts of link in footer section
	    WebElement footerdriver=driver.findElement(By.id("gf-BIG"));
	    System.out.println(footerdriver.findElements(By.tagName("a")).size());
	    //Counts of links in specific footer column
	    WebElement columndriver=footerdriver.findElement(By.xpath("//table[@class='gf-t']/tbody/tr/td[1]/ul"));
	    System.out.println("Link count in first column: "+columndriver.findElements(By.tagName("a")).size());		
	    //Click on the each link in the footer and check if the page is opening or not
	    for(int i=1;i<columndriver.findElements(By.tagName("a")).size();i++)
	    {
	    	String newTab=Keys.chord(Keys.CONTROL,Keys.ENTER);
	    	columndriver.findElements(By.tagName("a")).get(i).sendKeys(newTab);
	    	Thread.sleep(2000);
	    }
	    // Go to each and every tab and get the title of each page
	    Set<String>windows=driver.getWindowHandles();
	    Iterator<String>it=windows.iterator();
	    String parentid=it.next();
	    while(it.hasNext()) {
	    	driver.switchTo().window(it.next());
	    	System.out.println(driver.getTitle());
	    }
	    driver.switchTo().window(parentid);
	    System.out.println(driver.getTitle());
	    System.out.println(driver.getCurrentUrl());
	    driver.quit();

	}

}
