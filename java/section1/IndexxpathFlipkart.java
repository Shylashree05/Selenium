package section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IndexxpathFlipkart {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		
		WebElement searchbar = driver.findElement(By.xpath("//input[@type='text']"));
		searchbar.sendKeys("samsung mobiles");
		searchbar.submit();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//div[text()='Price -- Low to High']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("(//span[text()='Add to Compare'])[1]")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("(//span[text()='Add to Compare'])[3]")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("(//span[text()='Add to Compare'])[5]")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("(//span[text()='Add to Compare'])[24]")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("(//span[text()='Add to Compare'])[23]")).submit();
		Thread.sleep(2000);
		
		WebElement text = driver.findElement(By.xpath("//div[text()='You have already selected 4 products']"));
		if(text.isDisplayed())
			System.out.println("Warnning message is displayed");
		else
			System.out.println("Warnning message is not displayed");
		
		driver.quit();
	}

}
