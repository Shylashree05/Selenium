package section1;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Brokenlinkfacebook {

	public static void main(String[] args) throws InterruptedException, IOException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		
		List<WebElement> allLinks = driver.findElements(By.tagName("a"));
		for(WebElement link:allLinks) {
			String hrefValue= link.getAttribute("href");
			URL url = new URL(hrefValue);
			HttpURLConnection con = (HttpURLConnection)url.openConnection();
			con.connect();
			int responseCode = con.getResponseCode();
			if(responseCode>=400) {
				System.out.println("The broken link is : "+link.getText());
			}
		}
	}

}
