package section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpathdemo2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//section[text()='Button']")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//button[text()='Yes']")).click();
		Thread.sleep(3000);
		
		WebElement display = driver.findElement(By.xpath("//span[text()='You selected \"Yes\"']"));
		Thread.sleep(3000);
		
		if(display.isDisplayed())
			System.out.println("You selected \"Yes\" message is displayed");
		else
			System.out.println("You selected \\\"No\\\"");

	}

}
