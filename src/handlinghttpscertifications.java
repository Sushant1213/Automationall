import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class handlinghttpscertifications {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//handling ssl certfications
		ChromeOptions options=new ChromeOptions();
		options.setAcceptInsecureCerts(true);
		WebDriver driver=new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://expired.badssl.com/");
		System.out.println(driver.getTitle());
		
		//
		
		//-----Explore chrome options to set proxies,plugins & paths on chrome browse
				//option.addExtensions(new File("/path/to/extension.crx"));// download any extension and give its path
				
				//proxy
				/*
				ChromeOptions option=new ChromeOptions();
				option.setCapability("proxy", false);
				Proxy proxy=new Proxy();
				proxy.setHttpProxy("ipaddres");
				//Blocking pop up window
				driver.switchTo().newWindow(WindowType.TAB);
				Set<String> handles=driver.getWindowHandles();
				Iterator<String> it=handles.iterator();
				String parent=it.next();
				String child=it.next();
				driver.switchTo().window(child);
				driver.get("https://www.spicejet.com/");
				option.setExperimentalOption("excludeSwitches", driver);
				Arrays.asList("disable-popup-blocking");
				System.out.println(driver.getTitle());
				*/
				//Set download directiories
		/*
				ChromeOptions option=new ChromeOptions();
				WebDriver driver=new ChromeDriver(option);
				Map<String,Object> profs=new HashMap<String,Object>();
				profs.put("download.default-directory", "/diectory/path");
				option.setExperimentalOption("profs", profs);
				// Maximizing browser and deleting cookies
				driver.manage().window().maximize();
				driver.manage().deleteAllCookies();
				driver.manage().deleteCookieNamed("Sessionkey");*/
				

		

	}

}
