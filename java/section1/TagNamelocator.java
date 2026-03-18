package section1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TagNamelocator {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		List<WebElement> allLink = driver.findElements(By.tagName("a"));
		for(WebElement link:allLink) {
			String text = link.getText();
			System.out.println(text);
			Thread.sleep(1000);
		}

	}

}
