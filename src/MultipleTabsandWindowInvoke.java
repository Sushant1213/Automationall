import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleTabsandWindowInvoke {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		/*
		  Naviage to the angular website and then fill in the name field with the first website name available at the Rahulshettyacademy.com website
		  */
				WebDriver driver=new ChromeDriver();
				driver.manage().window().maximize();
				driver.get("https://rahulshettyacademy.com/angularpractice/");
				driver.switchTo().newWindow(WindowType.TAB);
				driver.get("https://rahulshettyacademy.com/");
				Set<String> handles=driver.getWindowHandles();
				Iterator<String> it=handles.iterator();
				String parentid=it.next();
				String childid=it.next();
				driver.switchTo().window(childid);
				JavascriptExecutor js= (JavascriptExecutor)driver;
				js.executeScript("window.scrollBy(0,2000)");
				Thread.sleep(2000);
				String course=driver.findElements(By.cssSelector("a[href*='https://courses.rahulshettyacademy.com/p']")).get(1).getText();
				driver.switchTo().window(parentid);
				//driver.findElement(By.cssSelector("[name='name']")).sendKeys(course);
				WebElement name=driver.findElement(By.cssSelector("[name='name']"));
				name.sendKeys(course);
				Thread.sleep(2000);
				System.out.println(name.getRect().getDimension().getHeight());
				System.out.println(name.getRect().getDimension().getWidth());
				driver.quit();


	}

}
