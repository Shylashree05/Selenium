package section2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownDemo3 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("//section[text()='Dropdown']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[text()='Multi Select']")).click();
		Thread.sleep(2000);
		
		WebElement multiselect = driver.findElement(By.xpath("//select[@id='select-multiple-native']"));
		Thread.sleep(2000);
		Select sel = new Select(multiselect);
		Thread.sleep(2000);
		
		
		if(sel.isMultiple())
			System.out.println("It is a multiselect dropdown");
		else
			System.out.println("It is not a multiselect dropdown");
		
		sel.selectByVisibleText("Mens Casual Premium ...");
		Thread.sleep(2000);
		sel.selectByVisibleText("Solid Gold Petite Mi...");
		Thread.sleep(2000);
		sel.selectByVisibleText("Mens Cotton Jacket...");
		Thread.sleep(2000);
		
		sel.deselectByVisibleText("Solid Gold Petite Mi...");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//button[text()='Add']")).click();
		Thread.sleep(2000);
		
		List<WebElement> allprice = driver.findElements(By.xpath("//tbody/tr/td[2]"));
		double sum=0;
		for(WebElement price:allprice) {
			double p =Double.parseDouble(price.getText());
			sum=sum+p;
		}
		System.out.println("Total price is = "+sum);
		
	}

}
