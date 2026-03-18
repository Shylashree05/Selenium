package section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpathflipkart {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		
		WebElement product = driver.findElement(By.xpath("//input[contains(@placeholder,'Search for Products')]"));
		product.sendKeys("iphone 17");
	    product.submit();
	    
	    driver.findElement(By.xpath("//div[@class='jIjQ8S']")).click();
	    
	    driver.quit();
	}

}
