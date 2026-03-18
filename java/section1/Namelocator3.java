package section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Namelocator3 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.myntra.com/?utm_source=dms_google&utm_medium=dms_searchbrand_cpc&utm_campaign=dms_google_searchbrand_cpc_Search_Brand_Myntra_Brand_India_BM_TROAS_SOK_New&gad_source=1&gad_campaignid=20443628324&gbraid=0AAAAADoxBh5QMAto0i2ewM6pgwmf57Qnl&gclid=CjwKCAiAqKbMBhBmEiwAZ3UboP3IcojG32koBMLrHIvPY1LzFd9EowVn1AZIHaAyDIMqk5mHgPI6HBoCAuwQAvD_BwE");
		Thread.sleep(2000);
		WebElement searchBar = driver.findElement(By.className("desktop-searchBar"));
		searchBar.sendKeys("watches");
		driver.findElement(By.className("desktop-submit")).click();
		
		String expectedTitle = "Watch";
		String actualTitle = driver.getTitle();
		
		if(actualTitle.contains(expectedTitle))
			System.out.println("Product list page is displayed");
		else
			System.out.println("Product list page is not displayed");
		
	}

}
