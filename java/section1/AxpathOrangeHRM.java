package section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AxpathOrangeHRM {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//butt[@type='submit']")).click();
		Thread.sleep(4000);
		driver.findElement(By.xpath("//span[text()='Admin']")).click();
		Thread.sleep(2000);
		WebElement adminEle = driver.findElement(By.xpath("//h6[text()='Admin']"));
		if(adminEle.isDisplayed())
			System.out.println("Admin page is displayed");
		else
			System.out.println("Admin page is not displayed");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//label[text()='Username']/../following-sibling::div/input")).sendKeys("Shylu");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("shylu");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
		Thread.sleep(2000);
		driver.findElement(By.linkText("Logout")).click();
		Thread.sleep(2000);
		WebElement loginEle = driver.findElement(By.xpath("//h5[text()='Login']"));
		if(loginEle.isDisplayed())
			System.out.println("Login page is displayed");
		else
			System.out.println("Login page is not displayed");
		driver.quit();
	}

}
