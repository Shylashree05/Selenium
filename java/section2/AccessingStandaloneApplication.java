package section2;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

public class AccessingStandaloneApplication {

	public static void main(String[] args) throws AWTException, InterruptedException {

		String app="calculator";
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_WINDOWS);
		r.keyRelease(KeyEvent.VK_WINDOWS);
		Thread.sleep(2000);
		
		char[] ch = app.toCharArray(); //converting string into character array
		for(char c:ch) { //foreach loop 
			int keyCode = KeyEvent.getExtendedKeyCodeForChar(c); //extracting the code for every character
			r.keyPress(keyCode);
			r.keyRelease(keyCode);
			Thread.sleep(1000);
		}
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
	}

}
