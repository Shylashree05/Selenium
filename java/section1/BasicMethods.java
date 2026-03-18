package section1;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasicMethods {

	public static void main(String[] args) throws InterruptedException {
		String expectedTitle = "Myntra";
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(3000);
		driver.get("https://www.facebook.com");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.manage().window().minimize();
		Thread.sleep(3000);
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.manage().window().setSize(new Dimension(200, 400));
		Thread.sleep(3000);
		driver.navigate().to("https://www.myntra.com/?utm_source=gh_rpvl&utm_medium=rpvl_rev&utm_campaign=gh_rpvl_inf_np_amn&gad_source=1&gad_campaignid=23444570588&gbraid=0AAAAA-qXQl3ItX2clPaaPWypaDSLov3Ij&gclid=Cj0KCQiAnJHMBhDAARIsABr7b84U_xiovC0MIeFgQTAKHzDTr0S814SQKIUY2gqbimUSvQyaZ96NJW0aAtuNEALw_wcB");
		Thread.sleep(3000);
		driver.manage().window().setPosition(new Point(200, 400));
		Thread.sleep(3000);
		driver.navigate().back();
		Thread.sleep(3000);
		driver.navigate().refresh();
		Thread.sleep(3000);
		driver.navigate().forward();
		String actualTitle = driver.getTitle();
		System.out.println(actualTitle);
		Thread.sleep(3000);
		
		if(actualTitle.contains(expectedTitle))
			System.out.println("Myntra application is displayed");
		else
			System.out.println("Myntra application is not displayed");
		

	}

}
