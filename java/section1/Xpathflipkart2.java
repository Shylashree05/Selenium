package section1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpathflipkart2 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		
		WebElement product = driver.findElement(By.xpath("//input[contains(@placeholder,'Search for Products')]"));
		product.sendKeys("iphone 17");
	    product.submit();
	    Thread.sleep(2000);
	    
	    String expectedurl = "https://www.flipkart.com/search?q=iphone%2017&otracker=search&otracker1=search&marketplace=FLIPKART&as-show=off&as=off";
	    Thread.sleep(2000);
	    String actualurl = driver.getCurrentUrl();
	    Thread.sleep(2000);
	    
	    if(actualurl.contains(expectedurl))
	    	System.out.println("Product list page is displayed");
	    else
	    	System.out.println("Product list page is not displayed");
	    
	    Thread.sleep(2000);
	    
	    List<WebElement> allProducts = driver.findElements(By.xpath("//div[@class='RG5Slk']"));
		for(WebElement link:allProducts) {
			String text = link.getText();
			System.out.println(text);
			Thread.sleep(2000);
	    	
	}

	}
}
