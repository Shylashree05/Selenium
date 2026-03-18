package section2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActionFlipKart {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(5000);
		
		WebElement searchbar = driver.findElement(By.xpath("(//input[@class='nw1UBF v1zwn25'])[1]"));
		searchbar.click();
		searchbar.sendKeys("samsung mobiles");
		searchbar.submit();
		Thread.sleep(2000);
		
		WebElement Left = driver.findElement(By.xpath("(//div[@class='G12X4V'])[1]"));
		Actions act1 = new Actions(driver);
		act1.dragAndDropBy(Left, 50, 0).perform();
		Thread.sleep(2000);
		
		WebElement Right = driver.findElement(By.xpath("(//div[@class='G12X4V'])[2]"));
		//Actions act2 = new Actions(driver);
		act1.dragAndDropBy(Right, -50, 0).perform();
//	OR	act2.clickAndHold(Right).perform();
//		act2.moveByOffset(-50, 0).perform();
		Thread.sleep(2000);
		

	}

}
