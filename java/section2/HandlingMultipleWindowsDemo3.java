package section2;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandlingMultipleWindowsDemo3 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//section[text()='Scroll']")).click();
		
		driver.findElement(By.xpath("(//section[text()='Scroll'])[2]")).click();
		
		driver.findElement(By.xpath("//a[text()='Horizontal']")).click();
						
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15) );
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Open In New Tab']")));
//		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Open In New Tab']")));	
		driver.findElement(By.xpath("//a[text()='Open In New Tab']")).click();
		
		String pId = driver.getWindowHandle();
		Set<String> allIds = driver.getWindowHandles();
		for(String id:allIds) {
			if(!id.equals(pId))
			driver.switchTo().window(id);
		}
//		Thread.sleep(2000);
//		Actions act = new Actions(driver);
//		act.scrollByAmount(5000, 0).perform();

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(5000,0)");
	}

}
