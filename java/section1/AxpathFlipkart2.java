package section1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AxpathFlipkart2 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		
		WebElement searchbar = driver.findElement(By.xpath("//input[@class='nw1UBF v1zwn25']"));
		searchbar.sendKeys("samsung mobiles");
		searchbar.submit();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//div[text()='Price -- Low to High']")).click();
		Thread.sleep(2000);
		List<WebElement> ProductName = driver.findElements(By.xpath("//div[@class='RG5Slk']"));
		List<WebElement> ProductPrice = driver.findElements(By.xpath("//div[@class='hZ3P6w DeU9vF']"));
		Thread.sleep(2000);
		
		int size = Math.min(ProductName.size(), ProductPrice.size());
		for(int i=0;i<size;i++) {
			
			String text=ProductName.get(i).getText();
			String cost=ProductPrice.get(i).getText();
			System.out.println(text+" ---> "+cost);
			Thread.sleep(2000);
			
		}
		
	}

}
