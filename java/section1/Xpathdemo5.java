package section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpathdemo5 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//input[@name='name']")).sendKeys("Shylu");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("Shylu@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Shylu@123");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Register']")).click();
		Thread.sleep(2000);
		
		String expectedurl = "https://demoapps.qspiders.com/ui/login";
		String actualurl = driver.getCurrentUrl();
		if(actualurl.contains(expectedurl))
			System.out.println("Login page validate successfully");
		else
			System.out.println("not successful");
		
		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("Shylu@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Shylu@123");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Login']")).submit();
		Thread.sleep(2000);

		WebElement actualmsg = driver.findElement(By.xpath("//div[text()='Signin successful']"));
		if(actualmsg.isDisplayed())
			System.out.println("Sign in msg is displayed successfully");
		else
			System.out.println("not displayed");
		
		driver.findElement(By.xpath("//a[contains(text(),'Register Now')]")).click();
		Thread.sleep(2000);
		
		String expectedurlreg = "https://demoapps.qspiders.com/ui";
		String actualurlreg = driver.getCurrentUrl();
		if(actualurlreg.contains(expectedurlreg))
			System.out.println("Registration page validate successfully");
		else
			System.out.println("not successful");
		


	}

}
