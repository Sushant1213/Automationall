import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class RelativeLocators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		// relative or friend locators
		//Below(),Above(),Toleftof(),Torightof()
		//above
		WebElement namebox=driver.findElement(By.cssSelector("[name='name']"));
		System.out.println(driver.findElement(RelativeLocator.with(By.tagName("label")).above(namebox)).getText());
		
		//below
		//System.out.println(driver.findElement(RelativeLocator.with(By.tagName("label")).below(namebox)).getText());
		WebElement password=driver.findElement(By.cssSelector("[for='dateofBirth']"));
		driver.findElement(RelativeLocator.with(By.tagName("input")).below(password)).click();
		//toLeftOf
		WebElement iceCream=driver.findElement(By.xpath("//label[@for='exampleCheck1']"));
		driver.findElement(RelativeLocator.with(By.tagName("input")).toLeftOf(iceCream)).click();
		System.out.println(driver.findElement(By.id("exampleCheck1")).isSelected());
		//toRightOf
			
		WebElement checkbox=driver.findElement(By.cssSelector("[for='exampleFormControlRadio1']"));
		driver.findElement(RelativeLocator.with(By.tagName("div")).toRightOf(checkbox)).click();
		System.out.println(driver.findElement(RelativeLocator.with(By.tagName("div")).toRightOf(checkbox)).getText());

	}

}
