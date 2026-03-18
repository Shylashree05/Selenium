package section2;

import java.awt.AWTException;
import java.awt.RenderingHints.Key;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoNameTextfield {

	public static void main(String[] args) throws InterruptedException, AWTException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(4000);
		
		
		WebElement name = driver.findElement(By.id("name"));
		WebElement email = driver.findElement(By.id("email"));
		name.sendKeys("Shylu");
		Thread.sleep(2000);
		
		name.sendKeys(Keys.CONTROL,"a");
		Thread.sleep(2000);
		
		name.sendKeys(Keys.CONTROL,"c");
		Thread.sleep(2000);
		
		email.sendKeys(Keys.CONTROL,"v");
		Thread.sleep(2000);
		
//		Robot r = new Robot();
//	OR	r.keyPress(KeyEvent.VK_SHIFT);
//		r.keyPress(KeyEvent.VK_S);
//		r.keyRelease(KeyEvent.VK_S);
//		r.keyRelease(KeyEvent.VK_SHIFT);
//		r.keyPress(KeyEvent.VK_H);
//		r.keyRelease(KeyEvent.VK_H);
//		r.keyPress(KeyEvent.VK_Y);
//		r.keyRelease(KeyEvent.VK_Y);
//		r.keyPress(KeyEvent.VK_L);
//		r.keyRelease(KeyEvent.VK_L);
//		r.keyPress(KeyEvent.VK_U);
//		r.keyRelease(KeyEvent.VK_U);
//		
//		Thread.sleep(2000);
//		
//		r.keyPress(KeyEvent.VK_CONTROL);
//		r.keyPress(KeyEvent.VK_A);
//		r.keyRelease(KeyEvent.VK_A);
//				
//		Thread.sleep(2000);
//
//		r.keyPress(KeyEvent.VK_C);
//		r.keyRelease(KeyEvent.VK_C);
//		r.keyRelease(KeyEvent.VK_CONTROL);
//		
//		Thread.sleep(2000);
//
//		r.keyPress(KeyEvent.VK_TAB);
//		r.keyRelease(KeyEvent.VK_TAB);
//		
//		Thread.sleep(2000);
//
//		r.keyPress(KeyEvent.VK_CONTROL);
//		r.keyPress(KeyEvent.VK_V);
//		r.keyRelease(KeyEvent.VK_V);
//		r.keyRelease(KeyEvent.VK_CONTROL);
		
		
		
	}

}
