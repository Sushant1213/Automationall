import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebelementScreenshot {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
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
		String course=driver.findElements(By.cssSelector("a[href*='https://courses.rahulshettyacademy.com/p']")).get(1).getText();
		System.out.println(course);
		driver.switchTo().window(parentid);
		//driver.findElement(By.cssSelector("[name='name']")).sendKeys(course);
		WebElement name=driver.findElement(By.cssSelector("[name='name']"));
		name.sendKeys(course);
		File file=name.getScreenshotAs(OutputType.FILE);
		File DestFile=new File("C:\\Sushant\\Selenium\\Screenshots\\screenshot_element1.png");
		FileUtils.copyFile(file,DestFile );
		FileUtils.copyFile(file,new File("logo1.png"));
		
		// Height and width of webelememt
		Thread.sleep(2000);
		System.out.println("Height :"+ name.getRect().getDimension().getHeight());
		System.out.println("Width: "+name.getRect().getDimension().getWidth());
		Thread.sleep(2000);
		driver.quit();

	}

}
