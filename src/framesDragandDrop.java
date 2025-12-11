import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class framesDragandDrop {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		// https://jqueryui.com/droppable/: Drag and drop
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://jqueryui.com/droppable/");
		driver.switchTo().frame(driver.findElement(By.cssSelector(".demo-frame")));
		Actions a = new Actions(driver);
		WebElement source=driver.findElement(By.id("draggable"));
		WebElement target=driver.findElement(By.id("droppable"));
		Thread.sleep(2000);
		a.dragAndDrop(source, target).build().perform();
		
		//count of frames in webpage
		System.out.println(driver.findElements(By.tagName("iframe")).size());
		
		// move out of frame
		driver.switchTo().defaultContent();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,250)", "");
		
		driver.findElement(By.cssSelector(".icon-eye-open")).click();
		driver.quit();


	}

}
