import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screenshot {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,550)");
		File SrcFile= ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File DestFile=new File("C:\\Sushant\\Selenium\\Screenshots\\screenshot1.png");
		FileUtils.copyFile(SrcFile,DestFile);
		//FileUtils.copyFile(SrcFile,new File("C:\\Sushant\\Selenium\\Screenshots\\screenshot9.png"));
		driver.quit();
		
		
		//C:\Sushant\Selenium\Screenshots
	}

}
