package section1;

import org.openqa.selenium.chrome.ChromeDriver;

public class BasicValidationMethod {

	public static void main(String[] args) throws InterruptedException {
		String expectedUrl = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
		String expectedTitle = "Facebook";
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(3000);
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		String actualTitle = driver.getTitle();
		String actualUrl = driver.getCurrentUrl();
		System.out.println(actualTitle);
		System.out.println(actualUrl);
		if(actualUrl.contains(expectedUrl)) 
			System.out.println("Url validation successful");
		else
			System.out.println("Url validation failed");
		String sourceCode = driver.getPageSource();
		System.out.println(sourceCode);
		
		if(actualTitle.contains(expectedTitle))
			System.out.println("Title validation successful");
		else
			System.out.println("Title validation failed");
			
		
	}
}
