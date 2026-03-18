package section2;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoappKeysEnum {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(4000);
		
		driver.findElement(By.id("name")).sendKeys("Shylu",Keys.TAB);
		Thread.sleep(2000);
		driver.findElement(By.id("email")).sendKeys("shylu@gmail.com",Keys.TAB);
		Thread.sleep(2000);
		driver.findElement(By.id("password")).sendKeys("Shylu@123",Keys.ENTER);
		Thread.sleep(2000);
	}

}
