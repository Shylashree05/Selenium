package section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpathdemo3 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//section[text()='Radio Button']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@value='Upi']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@value='office']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//button[text()='Continue']")).click();
		Thread.sleep(2000);
		
		WebElement actualmsg = driver.findElement(By.xpath("//div[@class='go2072408551']e"));
		Thread.sleep(2000);
		
		if(actualmsg.isDisplayed())
			System.out.println("message is displayed");
		else
			System.out.println("message not displayed");
		
	}

}
