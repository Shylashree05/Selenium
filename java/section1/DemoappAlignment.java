package section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoappAlignment {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(4000);
		
		WebElement text = driver.findElement(By.xpath("//input[@placeholder='Enter your name']"));
		System.out.println(text.getAttribute("placeholder"));
		
		WebElement nameTF = driver.findElement(By.xpath("//input[@name='name']"));
		int namelocation = nameTF.getLocation().getX();
		//Thread.sleep(3000);
		
		WebElement emailTF = driver.findElement(By.xpath("//input[@name='email']"));
		int emaillocation = emailTF.getLocation().getX();
		//Thread.sleep(3000);
		
		if(namelocation==emaillocation)
			System.out.println("Name and Email textfield are in the same alignment "+namelocation +" "+emaillocation);
		else
			System.out.println("Name and Email textfield are not in the same alignment");
		
		driver.findElement(By.xpath("//section[text()='Button']")).click();
		Thread.sleep(3000);
		
		WebElement yesbutton = driver.findElement(By.xpath("//button[text()='Yes']"));
		String yesbuttoncolor = yesbutton.getCssValue("background-color");
		String yesbuttonheight = yesbutton.getCssValue("height");
		
		System.out.println("Background color of yes button = "+yesbuttoncolor +" Height of yes button + "+ yesbuttonheight);
		
	}

}
