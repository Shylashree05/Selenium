package section2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActionDemo {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("//section[text()='Button']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[text()='Right Click']")).click();
		Thread.sleep(2000);
		
		WebElement rightclick = driver.findElement(By.xpath("//button[text()='Right Click']"));
		Actions act = new Actions(driver);
		Thread.sleep(2000);
		act.contextClick(rightclick).perform();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//div[text()='Yes']")).click();
		Thread.sleep(2000);
		
		WebElement validateYes = driver.findElement(By.xpath("//span[text()='You selected \"Yes\"']"));
		Thread.sleep(2000);
		
		if(validateYes.isDisplayed())
			System.out.println("Yes Message is displayed");
		else
			System.out.println("Yes Message is not displayed");
		
		driver.findElement(By.xpath("//a[text()='Double Click']")).click();
		Thread.sleep(2000);
		
		WebElement doubleClick = driver.findElement(By.xpath("//button[text()='No']"));
		Actions act2 = new Actions(driver);
		Thread.sleep(2000);
		act2.doubleClick(doubleClick).perform();
		Thread.sleep(2000);
		
		WebElement validateNo = driver.findElement(By.xpath("//span[text()='You selected \"No\"']"));
		Thread.sleep(2000);
		
		if(validateNo.isDisplayed())
			System.out.println("No message is displayed");
		else
			System.out.println("No message is not displayed");
		
	}

}
