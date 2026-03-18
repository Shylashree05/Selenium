package section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Idlocator {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		Thread.sleep(3000);
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(3000);
		
		WebElement nameTf = driver.findElement(By.id("name"));
		nameTf.sendKeys("Shylu");
		Thread.sleep(2000);
		
		WebElement emailTf = driver.findElement(By.id("email"));
		emailTf.sendKeys("shylu@gmail.com");
		Thread.sleep(2000);
		
		WebElement passwordTf = driver.findElement(By.id("password"));
		passwordTf.sendKeys("Shylu123");
		Thread.sleep(2000);
		
		driver.close();
	}

}
