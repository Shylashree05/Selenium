package section2;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import com.google.common.io.Files;

public class MouseActionDemo4 {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("//section[text()='Date & Time Picker']")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//section[text()='Time Picker']")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//a[text()='Time Picker Clock']")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//input[@value='12:00 AM']")).click();
		Thread.sleep(3000);
		
		WebElement src1 = driver.findElement(By.xpath("//div[@class='MuiClock-wrapper css-1nob2mz']"));
		WebElement dest1 = driver.findElement(By.xpath("(//span[@class='MuiClockNumber-root css-1flhz3h'])[4]"));
		Thread.sleep(3000);
				
		Actions act = new Actions(driver);
		act.dragAndDrop(src1, dest1).perform();
		Thread.sleep(4000);
		
		WebElement src2 = driver.findElement(By.xpath("//div[@class='MuiClock-wrapper css-1nob2mz']"));
		WebElement dest2 = driver.findElement(By.xpath("(//span[@class='MuiClockNumber-root css-1flhz3h'])[7]"));
		Thread.sleep(3000);
		
		act.dragAndDrop(src2, dest2).perform();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//span[text()='PM']")).click();
		Thread.sleep(3000);
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("E:\\User\\Qspiders\\com.demp.project1\\Screenshots\\Clock.jpg");
		Files.copy(src, dest);
		
	}

}
