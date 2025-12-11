import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class practiceall {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		driver.manage().window().maximize();
		String [] itemsNeeded=  {"Cucumber","Carrot","Tomato","Banana","Apple","Mango","Water Melon","Cashews","Pomegranate","Strawberry"};
		
		
		

	}

}
