package section2;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FlipkartCartValidation {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		
		driver.findElement(By.xpath("//span[@class='b3wTlE']")).click();
		
		driver.findElement(By.name("q")).sendKeys("iphone 17", Keys.ENTER);
		
		driver.findElement(By.xpath("(//div[@class='jIjQ8S'])[1]")).click();
		
		String pId = driver.getWindowHandle();
		Set<String> allIds = driver.getWindowHandles();
		for(String id:allIds) {
			if(!id.equals(pId)) {
				driver.switchTo().window(id);
			}
		}
		
		driver.findElement(By.xpath("//div[@style='transform:translateY(0px) scale(1)']")).click();

//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Item added to cart']")));
		
		WebElement meassge = driver.findElement(By.xpath("//div[text()='Item added to cart']"));
		if(meassge.isDisplayed())
			System.out.println("Item added to the cart");
		else
			System.out.println("Item not added to cart");
		
		driver.findElement(By.xpath("(//img[@class='gNunGE'])[2]")).click();
		
		WebElement price = driver.findElement(By.xpath("//div[@class='oyozru']"));
		System.out.println("Price of the product : "+price.getText());
		
	}

}
