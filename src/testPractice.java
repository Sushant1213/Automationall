

import java.lang.StackWalker.Option;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class testPractice {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		// Autosuggestive dropdown----------------------------------
		driver.findElement(By.id("autosuggest")).sendKeys("in");
		Thread.sleep(1000);
		List<WebElement> options=driver.findElements(By.xpath("//li[@class='ui-menu-item']/a"));
		System.out.println(options.size());
		for (WebElement option:options)
		{
			if(option.getText().equalsIgnoreCase("india"))
			{
				option.click();
				break;
			}
			//System.out.println(option.getText());
		}
		
		
		
		
		//Static dropdown-------------------------------------------------------------------------------
		WebElement staticDropdown=driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		Select dropdown=new Select(staticDropdown);
		dropdown.selectByIndex(2);
		System.out.println(dropdown.getFirstSelectedOption().getText());
		dropdown.selectByVisibleText("USD");
		System.out.println(dropdown.getFirstSelectedOption().getText());
		dropdown.selectByValue("INR");
		System.out.println(dropdown.getFirstSelectedOption().getText());
		
				
		//Updated dropdowns------------------------------------------------------------------------------
		driver.findElement(By.id("divpaxinfo")).click();
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		Thread.sleep(1000);
		// 4 adults 
		for (int i=1;i<5;i++)
		{
			driver.findElement(By.id("hrefIncAdt")).click();
		}
		// 2 childs 
		for(int i=0;i<2;i++)
		
		{
			driver.findElement(By.id("hrefIncChd")).click();
		}
		// 3 infants
		for (int i=0;i<3;i++)
		{
			driver.findElement(By.id("hrefIncInf")).click();
		}
		
		
		System.out.println("Added passenger list is : "+driver.findElement(By.id("divpaxinfo")).getText());
		Assert.assertEquals(driver.findElement(By.id("divpaxinfo")).getText(), "5 Adult, 2 Child, 3 Infant");
		
		driver.findElement(By.xpath("//input[@value='Done']")).click();
		
		//Dynamic dropdowns------------------------------------------------------------------------------
		//Validating the one way check box is selected by deafult or not and if the one way checkox is selected then return date field should be disbled
		System.out.println("Is the one way check box selected : " + driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_0")).isSelected());
		Assert.assertTrue(driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_0")).isSelected());
		// The return date field is disabled but it is still returning true value because the field gets enabled on getting clicked
		System.out.println("Is the return date field enabled : " + driver.findElement(By.id("ctl00_mainContent_view_date2")).isEnabled());
		
		//Now validating whether the return date is getting enabled or not on slecting the round trip
		driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();
		System.out.println(driver.findElement(By.id("Div1")).getDomAttribute("style"));
		if (driver.findElement(By.id("Div1")).getDomAttribute("style").contains("1"))
		{
			System.out.println("Return date field is enabled on selecting the round trip");
			Assert.assertTrue(true);
		}
		else
		{
			System.out.println("Return date field is not enabled on selecting the round trip");
			Assert.assertTrue(false);
		}
		
		
		//Selecting the one way trip and validating that return date is not getting enabled
		driver.findElement(By.cssSelector("#ctl00_mainContent_rbtnl_Trip_0")).click();
		System.out.println(driver.findElement(By.id("Div1")).getDomAttribute("style"));
		if(driver.findElement(By.id("Div1")).getDomAttribute("style").contains("0.5"))
		{
			System.out.println("Return date field is not getting enabled on selecting the one way trip");
		    Assert.assertTrue(true);
			
		}
		else
		{
			System.out.println("Return date field is getting enabled on selecting the one way trip");
			Assert.assertTrue(false);
		}
		
		//searching the origin and destination and then selecting the travel date
		
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		driver.findElement(By.xpath("//a[@value='DEL']")).click();
		Thread.sleep(1000);
		//driver.findElement(By.xpath("(//a[@value='MAA'])[2]")).click();
		//Parent child relationship
		driver.findElement(By.xpath("//div[@id='ctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='MAA']")).click();
		driver.findElement(By.cssSelector("a[class*='ui-state-active']")).click();
						
		//Checkboxes----------------------------------------------------
		System.out.print("Checkbox size = ");
		System.out.println(driver.findElements(By.xpath("//input[@type='checkbox']")).size());
		//validating whether the checkboxes is selected or not
		Assert.assertFalse(driver.findElement(By.id("ctl00_mainContent_chk_IndArm")).isSelected());
		System.out.println("Is the Indian Armed forces checkbox selected: "+driver.findElement(By.id("ctl00_mainContent_chk_IndArm")).isSelected());
		//Selcting the checkbox and then validating
		Thread.sleep(1000);
		driver.findElement(By.id("ctl00_mainContent_chk_IndArm")).click();
		Assert.assertTrue(driver.findElement(By.id("ctl00_mainContent_chk_IndArm")).isSelected());
		System.out.println("Is the Indian Armed forces checkbox selected: "+driver.findElement(By.id("ctl00_mainContent_chk_IndArm")).isSelected());
				
		//searching
		driver.findElement(By.id("ctl00_mainContent_btn_FindFlights")).click();
		
	}

}
