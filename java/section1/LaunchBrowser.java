package section1;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchBrowser {
	public static void main(String []args) throws InterruptedException  
	{
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(2000);
//		driver.get("https://www.instagram.com/?hl=en");
//		Thread.sleep(2000);
//		driver.manage().window().maximize();
//		Thread.sleep(2000);
//		driver.manage().window().minimize();
//		Thread.sleep(2000);
//		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.manage().window().setSize(new Dimension(200, 400));
		Thread.sleep(2000);
		driver.manage().window().setPosition(new Point(200, 400));
	}

}
