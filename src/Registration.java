import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Registration {
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		String mail="sushant.kumar@datanova.co.in";
		String phone="00000009";
		String password="datanova";
		driver.get("https://httpstest.datanova.com/branchwebshop");
		driver.findElement(By.cssSelector("a[href*='logginn']")).click();
		driver.findElement(By.cssSelector("a[href*='registrer']")).click();
		System.out.println(driver.getTitle());
		driver.findElement(By.id("firstname")).sendKeys("Sushant");
		driver.findElement(By.id("e-mail")).sendKeys(mail);
		driver.findElement(By.id("Mobile_Nr")).sendKeys(phone);
		driver.findElement(By.id("Password1")).sendKeys(password);
		driver.findElement(By.id("ConfirmPassword")).sendKeys(password);
		driver.findElement(By.id("tofccheck")).click();
		driver.findElement(By.id("btnLogin")).click();
		
	   //boolean validation=driver.findElement(By.cssSelector("div[class*=validation-summary-errors]")).isDisplayed();
		try
	{
		boolean validation=driver.findElement(By.cssSelector("div[class*='validation-summary-errors']")).isDisplayed();
		System.out.println(validation);
			String error=driver.findElement(By.cssSelector("div[class*='validation-summary-errors']")).getText();
			System.out.println(error);
			System.out.println("Mail id :"+mail+" or phone number: "+ phone +" is already registered");
			driver.findElement(By.cssSelector("div[class*='back-btn'] a")).click();
			driver.findElement(By.id("UserId")).sendKeys(mail);
			driver.findElement(By.id("Password")).sendKeys(password);
			driver.findElement(By.id("btnLogin")).click();
			driver.findElement(By.cssSelector(".user-initial")).click();
			driver.findElement(By.cssSelector("a[href*='profil']")).click();
			driver.findElement(By.cssSelector("a[href*='#tab-2']")).click();
			//Thread.sleep(3000);
			driver.findElement(By.xpath("//button[@id='profile-delete']/span")).click();
			//Thread.sleep(2000);
		  driver.findElement(By.xpath("//button[@class=\"btn btn-yes dnm-yes dnm-acceptance\" and @style=\"display: block;\"] ")).click();
		  WebDriverWait b= new WebDriverWait(driver,Duration.ofSeconds(40));
		b.until(ExpectedConditions.titleIs("Test Forside"));
		System.out.println("Profile deleted Register to login");
		  //Thread.sleep(3000);
		  driver.quit();
				
	}
		
		catch(Exception a){
				
		//https://httpstest.datanova.com/branchwebshop
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://outlook.office.com/mail/");
		Set<String>handels=driver.getWindowHandles();
		Iterator<String> it=handels.iterator();
		String reg=it.next();
		String otp=it.next();
		driver.switchTo().window(otp);
		driver.findElement(By.id("i0116")).sendKeys("sushant.kumar@datanova.co.in");
		driver.findElement(By.id("idSIButton9")).click();
		 driver.findElement(By.id("aadTile")).click();
		 driver.findElement(By.id("i0118")).sendKeys("dn@123..");
		 driver.findElement(By.id("idSIButton9")).click();
		 driver.findElement(By.id("idSIButton9")).click();
		 //driver.findElement(By.cssSelector(".signinTxt")).click();
		 driver.findElement(By.xpath("(//div[@draggable='true'])[10]")).click();
		 driver.findElement(By.cssSelector(".IjzWp.XG5Jd.gy2aJ.Ejrkd.lME98")).click();
		Thread.sleep(2000);
			 System.out.println(driver.findElement(By.cssSelector("div[style='font-weight:bold; padding:15px; font-size:25px']")).getText());
			 
			String otpText=driver.findElement(By.cssSelector("div[style='font-weight:bold; padding:15px; font-size:25px']")).getText();
				
		driver.switchTo().window(reg);
		driver.findElement(By.id("OTP")).sendKeys(otpText);
		driver.findElement(By.id("btnVerification")).click();
		System.out.println(driver.findElement(By.className("otp-success")).getText());
		//login
		driver.findElement(By.id("UserId")).sendKeys(mail);
		driver.findElement(By.id("Password")).sendKeys(password);
		driver.findElement(By.id("btnLogin")).click();
		//Thread.sleep(2000);
		WebDriverWait u=new WebDriverWait(driver, Duration.ofSeconds(15));
		u.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".user-initial")));
		System.out.println("Congratulations you are logged in Sucessfully");
		driver.quit();
		
	}
	
	}

}


