import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class dropDown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		System.out.println(driver.getCurrentUrl());
		// Autosuggestive dropdowns------------
		System.out.println("---Autosuggestive dropdowns---");
		driver.findElement(By.id("autosuggest")).sendKeys("In");
		Thread.sleep(2000);
		List<WebElement> options = driver.findElements(By.xpath("//li[@class='ui-menu-item']/a"));
		System.out.println(driver.findElements(By.xpath("//li[@class='ui-menu-item']/a")).size());
		for (WebElement option : options) {
			if (option.getText().equalsIgnoreCase("India"))
			{
				option.click();
				break;
			}
		}
		// Static dropdown-----------
		System.out.println("Static dropdown");
		WebElement staticDropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		Select dropdown = new Select(staticDropdown);
		dropdown.selectByIndex(3);
		System.out.println(dropdown.getFirstSelectedOption().getText());
		dropdown.selectByValue("INR");
		System.out.println(dropdown.getFirstSelectedOption().getText());
		dropdown.selectByVisibleText("AED");
		System.out.println(dropdown.getFirstSelectedOption().getText());

		// Updated dropdowns-------------
		System.out.println("-----Updated dropdowns-----");
		driver.findElement(By.id("divpaxinfo")).click();
		for (int i = 0; i < 3; i++) {
			driver.findElement(By.id("hrefIncAdt")).click();
		}
		driver.findElement(By.id("hrefIncChd")).click();
		driver.findElement(By.id("hrefIncInf")).click();
		driver.findElement(By.id("btnclosepaxoption")).click();
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		Assert.assertEquals(driver.findElement(By.id("divpaxinfo")).getText(), "4 Adult, 1 Child, 1 Infant");

		// Dynamic dropdown---------------
		System.out.println("-----Dynanic dropdowns-----");
		// validating for the one way/round trip and the returning date is enabled or
		// disabled for th
		System.out.println(driver.findElement(By.name("ctl00$mainContent$view_date2")).isEnabled());// the option is
																									// disabled but it
																									// is still
																									// returning true
																									// value because it
																									// gets enabled on
																									// getting clicked
		System.out.println(driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_0")).isSelected());
		// Validating if the one way checkbox is selected or not
		Assert.assertTrue(driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_0")).isSelected());
		// selcting the round trip and validating if the returning date is getting
		// enabled or not
		System.out.println(driver.findElement(By.id("Div1")).getAttribute("style"));
		driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();
		Thread.sleep(1000);
		System.out.println(driver.findElement(By.id("Div1")).getAttribute("style"));
		if (driver.findElement(By.id("Div1")).getAttribute("style").contains("1")) {
			System.out.println("Is enabled");
			Assert.assertTrue(true);
		} else {
			Assert.assertTrue(false);
		}
		// Again selecting the one way and validating the same
		driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_0")).click();
		System.out.println(driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_0")).isSelected());
		Assert.assertTrue(driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_0")).isSelected());
		// Selecting origin and destination
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		driver.findElement(By.xpath("//a[@value='MAA']")).click();
		// driver.findElement(By.xpath("//a[@value='DEL']")).click();
		// driver.findElement(By.xpath("(//a[@value='DEL'])[2]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='DEL']"))
				.click();
		// Selecting the date of travel
		driver.findElement(By.cssSelector("a[class*='ui-state-active']")).click();
		Thread.sleep(2000);
		System.out.println(driver.findElement(By.id("ctl00_mainContent_view_date1")).getAttribute("value"));

		// selecting checboxes--------------

		System.out.print("Checkbox size: ");
		System.out.println(driver.findElements(By.cssSelector("input[type='checkbox']")).size());
		System.out.println(driver.findElement(By.cssSelector("input[name*='IndArm']")).isSelected());
		Assert.assertFalse(driver.findElement(By.id("ctl00_mainContent_chk_IndArm")).isSelected());
		driver.findElement(By.cssSelector("input[name*='IndArm']")).click();
		System.out.println(driver.findElement(By.cssSelector("input[name*='IndArm']")).isSelected());
		Assert.assertTrue(driver.findElement(By.id("ctl00_mainContent_chk_IndArm")).isSelected());

		// Selecting the date of travel
		// driver.findElement(By.cssSelector("[class*='ui-state-highlight']")).click();

		// Searching
		driver.findElement(By.id("ctl00_mainContent_btn_FindFlights")).click();
        Thread.sleep(3000);
		driver.quit();
	}

}
