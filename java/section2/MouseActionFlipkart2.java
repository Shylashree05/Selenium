package section2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActionFlipkart2 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(5000);
		
		WebElement login = driver.findElement(By.xpath("//span[text()='Login']"));
		Actions act = new Actions(driver);
		act.moveToElement(login).perform();
		Thread.sleep(2000);
		
		List<WebElement> allOpt = driver.findElements(By.xpath("//div[@class='kjvDdb']"));
		for(WebElement opt:allOpt) {
			String option = opt.getText();
			if(option.startsWith("B")) {
				System.out.println(option);
			}
		}
		
		
		
		

	}

}
