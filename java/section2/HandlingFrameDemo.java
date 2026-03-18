package section2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFrameDemo {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//section[text()='Frames']")).click();
		
		driver.findElement(By.xpath("//section[text()='iframes']")).click();
		
		Thread.sleep(2000);
		driver.switchTo().frame(0);
		driver.findElement(By.id("username")).sendKeys("Shylu");
		
		driver.findElement(By.id("password")).sendKeys("shylu123");
		
		driver.findElement(By.id("submitButton")).click();
		
		driver.switchTo().defaultContent();
		
		driver.findElement(By.xpath("//a[text()='Multiple iframe']")).click();
		Thread.sleep(2000);
		
		driver.switchTo().frame(0);
		driver.findElement(By.id("email")).sendKeys("Admin@gmail.com");
		
		driver.findElement(By.id("password")).sendKeys("Admin@1234");
		
		driver.findElement(By.id("confirm-password")).sendKeys("Admin@1234");
		
		driver.findElement(By.id("submitButton")).click();
		
		driver.switchTo().defaultContent();
		
		driver.switchTo().frame(1);
		Thread.sleep(2000);
		driver.findElement(By.id("username")).sendKeys("SuperAdmin@gmail.com");
		
		driver.findElement(By.id("password")).sendKeys("SuperAdmin@1234");
		
		driver.findElement(By.xpath("//button[text()='Login']")).click();
		
		driver.switchTo().defaultContent();
		
		driver.findElement(By.xpath("//a[text()='Nested with Multiple iframe']")).click();
		
		Thread.sleep(2000);
		driver.switchTo().frame(0);
		Thread.sleep(2000);
		driver.switchTo().frame(0);
		
		driver.switchTo().frame(0);
		driver.findElement(By.id("email")).sendKeys("Admin@gmail.com");
		driver.switchTo().parentFrame();
		
		driver.switchTo().frame(1);
		driver.findElement(By.id("password")).sendKeys("Admin@1234");
		driver.switchTo().parentFrame();
		
		driver.switchTo().frame(2);
		driver.findElement(By.id("confirm")).sendKeys("Admin@1234");
		driver.switchTo().parentFrame();
		
		driver.switchTo().frame(3);
		driver.findElement(By.id("submitButton")).click();
		driver.switchTo().parentFrame();
		
		driver.switchTo().defaultContent();
		
		driver.quit();
	}

}
