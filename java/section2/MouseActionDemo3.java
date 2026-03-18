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

public class MouseActionDemo3 {

	public static void main(String[] args) throws InterruptedException, IOException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("//section[text()='Mouse Actions']")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//section[text()='Drag & Drop']")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//a[text()='Drag Position']")).click();
		Thread.sleep(3000);
		
		WebElement src1 = driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
		WebElement src2 = driver.findElement(By.xpath("//div[text()='Laptop Charger']"));
		WebElement src3 = driver.findElement(By.xpath("//div[text()='Mobile Cover']"));
		WebElement src4 = driver.findElement(By.xpath("//div[text()='Laptop Cover']"));
		
		
		WebElement dest1 = driver.findElement(By.xpath("//div[text()='Mobile Accessories']"));
		WebElement dest2 = driver.findElement(By.xpath("//div[text()='Laptop Accessories']"));
				
		Actions act = new Actions(driver);
		Thread.sleep(3000);
		act.dragAndDrop(src1, dest1).perform();
		Thread.sleep(3000);
		act.dragAndDrop(src2, dest2).perform();
		Thread.sleep(3000);
		act.dragAndDrop(src3, dest1).perform();
		Thread.sleep(3000);
		act.dragAndDrop(src4, dest2).perform();
		Thread.sleep(3000);
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("E:\\User\\Qspiders\\com.demp.project1\\Screenshots\\DragandDrop.jpg");
		Files.copy(src, dest);
		
		
	}

}
