package section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AxpathFlipkart {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		
	WebElement searchbar = driver.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More']"));
	searchbar.sendKeys("iphone 17");
	searchbar.submit();
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//div[text()='Price -- High to Low']")).click();
	Thread.sleep(2000);
	
	WebElement ProductName = driver.findElement(By.xpath("//div[text()='Apple iPhone 17 Pro Max (Silver, 2 TB)']"));
	WebElement ProductPrice = driver.findElement(By.xpath("//div[text()='Apple iPhone 17 Pro Max (Silver, 2 TB)']/../following-sibling::div/descendant::div[@class='hZ3P6w DeU9vF']"));
	// OR div[text()='Apple iPhone 17 Pro Max (Silver, 2 TB)']/../following-sibling::div//div[@class='hZ3P6w DeU9vF']
	System.out.println(ProductName.getText()+"----->"+ProductPrice.getText());
	Thread.sleep(2000);
	
	
	}

}
