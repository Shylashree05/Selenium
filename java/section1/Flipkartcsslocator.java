package section1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkartcsslocator {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		
		WebElement search = driver.findElement(By.cssSelector(".nw1UBF"));
		search.sendKeys("shoes");
		search.submit();
		//driver.findElement(By.cssSelector(".XFwMiH")).click();
		
		List<WebElement> count = driver.findElements(By.cssSelector(".bLCLBY"));
		System.out.println(count.size());
		
	}

}
