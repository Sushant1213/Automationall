import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		//Select the desired  option from the checkbox
		String checkbox="option3";
		driver.findElement(By.xpath("//div[@id='checkbox-example'] //input[@value='"+checkbox+"']")).click();
		String selectedChoice=driver.findElement(By.xpath("//div[@id='checkbox-example'] //input[@value='"+checkbox+"']/..")).getText();
		//driver.findElement(By.xpath("//div[@id='checkbox-example']/fieldset/label[3]/input")).click();
		//String selectedChoice=driver.findElement(By.xpath("//div[@id='checkbox-example']/fieldset/label[3]")).getText();
		System.out.println(selectedChoice);
		//Select the same option from the  dropdown
		WebElement dropdown=driver.findElement(By.id("dropdown-class-example"));

        Select s=new Select(dropdown);
        s.selectByVisibleText(selectedChoice);
        
		//send the same text in the text box
		driver.findElement(By.id("name")).sendKeys(selectedChoice);
		driver.findElement(By.id("alertbtn")).click();
		String text=driver.switchTo().alert().getText();
		System.out.println(text);
		driver.switchTo().alert().accept();
		// Verify in the alert whether the same text is present or not
		if(text.contains(selectedChoice))
		{
			System.out.println("Same text is present");
		}
		else
		{
			System.out.println("Same text is not present");
		}
		driver.quit();
		
	}

}
