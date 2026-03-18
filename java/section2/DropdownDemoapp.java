package section2;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import com.google.common.io.Files;

public class DropdownDemoapp {

	public static void main(String[] args) throws InterruptedException, IOException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("//section[text()='Dropdown']")).click();
		Thread.sleep(4000);
		
		WebElement countrycodeDD = driver.findElement(By.xpath("//select[@id='country_code']"));
		Thread.sleep(2000);
		Select sel1 = new Select(countrycodeDD);
		sel1.selectByIndex(2);
		Thread.sleep(2000);
		
		WebElement countryDD = driver.findElement(By.xpath("//select[@id='select3']"));
		Thread.sleep(2000);
		Select sel2 = new Select(countryDD);
		sel2.selectByValue("India");
		Thread.sleep(2000);
		
		WebElement stateDD = driver.findElement(By.xpath("//select[@id='select5']"));
		Thread.sleep(2000);
		Select sel3 = new Select(stateDD);
		sel3.selectByVisibleText("Karnataka");
		Thread.sleep(2000);
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("C:\\Users\\hp\\Desktop\\Screenshoot\\Dropdown.jpg");
		Files.copy(src, dest);

	}

}
