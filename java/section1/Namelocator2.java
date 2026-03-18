package section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Namelocator2 {

	public static void main(String[] args) throws InterruptedException {

		String expectedTitle = "Shoes";
		WebDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.get("https://www.amazon.in/");
		Thread.sleep(3000);
		
		WebElement searchTf = driver.findElement(By.name("field-keywords"));
		searchTf.sendKeys("Shoes");
		//searchTf.submit();
		driver.findElement(By.id("nav-search-submit-button")).click();
		
		String actualTitle = driver.getTitle();
		System.out.println(actualTitle);
		
		if(actualTitle.contains(expectedTitle))
			System.out.println("Project List page is displayed");
		else
			System.out.println("Project list page is not displayed");
		
		
	}

}
