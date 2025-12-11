import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class webTableSorting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		// click on the  first column
		driver.findElement(By.cssSelector("tr th:nth-child(1)")).click();
		//capture all webelements into list
	    List<WebElement>items=driver.findElements(By.xpath("//tbody/tr/td[1]"));
	    System.out.println(items.size());
	    /*   for(WebElement item:items)
	    {
	    	System.out.println(item.getText());
	    }
	    */
	    //capture text of all webelement in new list (original list)Using streams in java
	    List<String>orglist=items.stream().map(s->s.getText()).collect(Collectors.toList());
	    System.out.println(orglist);
	    
	    //sort on original list
	    List<String>sortedlist=orglist.stream().sorted().collect(Collectors.toList());
	    System.out.println(sortedlist);
	    //compare original list vs sorted list
	    Assert.assertTrue(orglist.equals(sortedlist));
	    //Scan the entity column with getText() of Rice -> then print the price of that entity
	    List<String>price;
	    do {
		    List<WebElement>items1=driver.findElements(By.xpath("//tbody/tr/td[1]"));
	    price=items1.stream().filter(s->s.getText().contains("Wheat")).map(s->getPriceVeggie(s)).collect(Collectors.toList());
	    price.forEach(a->System.out.println(a));
	    
	    if(price.size()<1)
	    {
	    	driver.findElement(By.xpath("//a[@aria-label='Next']")).click();
	    }
	    }while(price.size()<1);
	    
	   //Type in the search box and verify whether the result is visible on the page or not
	    String item="Rice";
	    driver.findElement(By.id("search-field")).sendKeys(item);
	   /* String recitem=driver.findElement(By.xpath("//tr/td[1]")).getText();
	    System.out.println(recitem);
	    Assert.assertEquals(recitem, item);*/
	    List<WebElement>recitem=driver.findElements(By.xpath("//tr/td[1]"));
	    List<WebElement>filterdlist=recitem.stream().filter(a->a.getText().contains(item)).collect(Collectors.toList());
	    
	    Assert.assertEquals(recitem.size(), filterdlist.size());

	    
	    
	    
	    
	    
	    

	}

	private static String getPriceVeggie(WebElement s) {
		// TODO Auto-generated method stub
		String pricevalue=s.findElement(By.xpath("following-sibling::td[1]")).getText();
		return pricevalue;
	}
	

}
