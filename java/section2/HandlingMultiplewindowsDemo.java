package section2;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.io.Files;

public class HandlingMultiplewindowsDemo {

	public static void main(String[] args) throws InterruptedException, IOException {


		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		
		driver.findElement(By.xpath("//section[text()='Browser Windows']")).click();
		
		driver.findElement(By.xpath("//a[text()='New Tab']")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.attributeContains(By.xpath("//a[text()='New Tab']"), "class", "text-orange-500 active"));
		
		driver.findElement(By.xpath("(//button[text()='view more'])[2]")).click();
		
		String pId = driver.getWindowHandle();
		Set<String> allIds = driver.getWindowHandles();
		for(String id:allIds) {
			if(!id.equals(pId)) {
				driver.switchTo().window(id);
			}
		}
		
		
		driver.findElement(By.xpath("//button[text()='Add to Cart']")).click();
				
		WebElement price = driver.findElement(By.xpath("//p[@class='text-gray-800 font-semibold text-lg mb-3']"));
		System.out.println("Price of the Product: "+price.getText());
				
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File(".\\Screenshots\\MultipleWindow.jpg"); //.-->current project directory
		Files.copy(src, dest);
	}

}
