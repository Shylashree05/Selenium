package section2;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class WindowScrollingMyntra {

	public static void main(String[] args) throws InterruptedException, AWTException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		Thread.sleep(2000);
		
		//Using keyboard action
//		Robot r = new Robot();
//		for(int i=0;i<3;i++) {
//			r.keyPress(KeyEvent.VK_PAGE_DOWN);
//			r.keyRelease(KeyEvent.VK_PAGE_DOWN);
//		}
		
		//Using mouse action
//		WebElement ele = driver.findElement(By.xpath("//a[text()=' ONLINE SHOPPING ']"));
//		Actions act = new Actions(driver);
//		act.scrollByAmount(0, 500).perform();
//		act.scrollToElement(ele).perform();
		
		//Using javascript executor interface
		JavascriptExecutor jse = (JavascriptExecutor)driver;
//		jse.executeScript("window.scrollTo(0,600);");
		jse.executeScript("window.scrollBy(0,700);");
	}

}
