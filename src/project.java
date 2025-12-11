import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class project {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		 WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
	     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	     //1.Navigate to the FitPeo Homepage:
	     //Open the web browser and navigate to FitPeo Homepage.
	     driver.get("https://www.fitpeo.com/");
	     //2.Navigate to the Revenue Calculator Page:
	    // From the homepage, navigate to the Revenue Calculator Page.
	     driver.findElement(By.cssSelector("a[href='/revenue-calculator']")).click();
	    // 3.Scroll Down to the Slider section:
	    // Scroll down the page until the revenue calculator slider is visible.
	     Thread.sleep(2000);
	     JavascriptExecutor js=(JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0,450)");
		//4.Adjust the Slider:
		/*Adjust the slider to set its value to 820. 
		we’ve highlighted the slider in red color, 
		Once the slider is moved the bottom text field value should be updated to 820*/
			
			
			
			
	//5.Update the Text Field:
	 /*Click on the text field associated with the slider.
	Enter the value 560 in the text field. Now the slider also should change accordingly*/
	Thread.sleep(2000);
	Actions a=new Actions(driver);
	a.moveToElement(driver.findElement(By.xpath("//input[@type='number']"))).click().keyDown(Keys.SHIFT).doubleClick().keyDown(Keys.BACK_SPACE).build().perform();
	JavascriptExecutor js1=(JavascriptExecutor)driver;
	Thread.sleep(2000);
	js1.executeScript("document.querySelector('input[type=\"number\"]').value='560';");
	Thread.sleep(2000);
	a.moveToElement(driver.findElement(By.xpath("//input[@type='number']"))).click().keyDown(Keys.SHIFT).keyDown(Keys.ARROW_UP).keyDown(Keys.ARROW_DOWN).build().perform();

	//6.Verify if the value has been updated

    String enteredValue = driver.findElement(By.xpath("//input[@type='number']")).getAttribute("value");

    System.out.println("Value in the text box: " + enteredValue);



    // Cleanup

    driver.quit();
	


	}

}
