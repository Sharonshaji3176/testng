package Testscript;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

//JavaScriptExecutor is an interface in selenium that allows you to execute javascript code directly inside the browser from your selenium test script
public class Javascriptexecutor extends Base{
	@Test
	public void javascriptexecutor() {
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		WebElement msg = driver.findElement(By.xpath("//input[@id='single-input-field']"));
		//msg.sendKeys("Welcome");
		//js.executeScript("arguments[0].value = 'value';",webelement name);
		js.executeScript("arguments[0].value = 'WELCOME';",msg);
		WebElement button = driver.findElement(By.xpath("//button[@id='button-one']"));
		//js.executeScript("arguments[0].click();",webelement name);
		js.executeScript("arguments[0].click();",button);
		//button.click();
		}
     @Test
     public void javasriptscroll() {
    	 driver.navigate().to("https://webdriveruniversity.com/");
    	 JavascriptExecutor js = (JavascriptExecutor)driver;
    	 js.executeScript("window.scrollBy(0,150)","");
    	 js.executeScript("window.scrollBy(0,-150)","");
    	 
     }

}