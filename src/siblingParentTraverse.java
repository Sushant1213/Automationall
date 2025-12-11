import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class siblingParentTraverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	
		/*
		 //header/div/a/parent::div/button[1]
		 parent to child://header/div/a
		 child to parent: //header/div/a/parent::div/
		 siblings :parent to child:- then again child to parent and again parent to child (which means one sibling to another)
		 //header/div/a/parent::div/button[1]
		  
		  //parent to child and then sibling to sibling
		   //header/div/button[1]/following-sibling::button[1]
		 */
		System.out.println(driver.findElement(By.xpath("//header/div/a")).getText());// parent to child traverse
		System.out.println(driver.findElement(By.xpath("//header/div/a/parent::div/button[1]")).getText());// parent to child and then child to parent and again to the another child
		System.out.println(driver.findElement(By.xpath("//header/div/button[1]/following-sibling::button[1]")).getText());
		// parent to child and then sibling to sibling
		
		System.out.println(driver.findElement(By.xpath("//header/div/button[3]")).getText());
		driver.quit();

	}

}
