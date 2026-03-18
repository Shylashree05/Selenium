package section2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownDemo2 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("//section[text()='Dropdown']")).click();
		Thread.sleep(4000);
		
		WebElement countryDD = driver.findElement(By.xpath("//select[@id='select3']"));
		Thread.sleep(2000);
		Select sel = new Select(countryDD);
		sel.selectByValue("India");
		Thread.sleep(2000);
		
		WebElement stateDD = driver.findElement(By.xpath("//select[@id='select5']"));
		Thread.sleep(2000);
		Select sel1 = new Select(stateDD);
		List<WebElement> allOpt = sel1.getOptions();
		List<String> a1 = new ArrayList<String>(); 
		for(WebElement List : allOpt) {
			a1.add(List.getText());
		}
		System.out.println("Before sorting");
		System.out.println(a1);
		Collections.sort(a1);
		System.out.println("After sorting");
		System.out.println(a1);
		
	}

}
