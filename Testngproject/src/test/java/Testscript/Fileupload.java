package Testscript;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class Fileupload extends Base{
	@Test
	public void fileUplaodUsingSendKeys() {
		driver.navigate().to("https://the-internet.herokuapp.com/upload");
		WebElement choosefile = driver.findElement(By.xpath("//input[@id='file-upload']"));
		choosefile.sendKeys("\"C:\\Users\\VIDHYA\\OneDrive\\Documents\\COMPLETION CERTIFICATE.pdf\"");
		WebElement fileupload = driver.findElement(By.xpath("//input[@id='file-submit']"));
		fileupload.click();
		
	}
	@Test
	public void fileUplaodUsingRobotClass() throws AWTException {
		driver.navigate().to("https://www.ilovepdf.com/pdf_to_word");
		WebElement fileupload = driver.findElement(By.xpath("//span[text()='Select PDF file']"));
		fileupload.click();
		StringSelection s  = new StringSelection("\"C:\\Users\\VIDHYA\\OneDrive\\Documents\\COMPLETION CERTIFICATE.pdf\"");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s, null);
		Robot robot = new Robot();
		robot.delay(2000);
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
	}

}