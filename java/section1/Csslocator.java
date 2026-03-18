package section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Csslocator {

	public static void main(String[] args) throws InterruptedException {

		String expectedUrl = "dashboard";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);
		
		driver.findElement(By.cssSelector("input[placeholder='Username']")).sendKeys("Admin");
		Thread.sleep(2000);
		
		driver.findElement(By.cssSelector("input[type='password']")).sendKeys("admin123");
		Thread.sleep(2000);

		driver.findElement(By.cssSelector(".oxd-button")).click();
		Thread.sleep(2000);
		
		String actualUrl = driver.getCurrentUrl();
		System.out.println(actualUrl.contains(expectedUrl)?"Dashboard page is displayed ": "Dashboard page is not displayed");
		
	}

}
