package section1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpathdemo4 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//section[text()='Check Box']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[text()='Selected']")).click();
		Thread.sleep(2000);
		
		WebElement emailcheckbox = driver.findElement(By.xpath("//input[@id='domain_a']"));
		WebElement sandalscheckbox = driver.findElement(By.xpath("//input[id='mode_ab']"));
		WebElement rtspcheckbox = driver.findElement(By.xpath("//input[id='mode_eb']"));
		Thread.sleep(2000);
		
		if(emailcheckbox.isSelected() && sandalscheckbox.isSelected() && rtspcheckbox.isSelected())
			System.out.println("The checkboxes are selected");
		else
			System.out.println("The checkboxes are not selected");
		Thread.sleep(2000);
		
		List<WebElement> allCheckbox = driver.findElements(By.xpath("//input[@type='checkbox']"));
		for(WebElement check:allCheckbox) {
			if(!check.isSelected()) {
				check.click();
				Thread.sleep(1000);
			}
			
		}

	}

}
