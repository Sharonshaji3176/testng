package Testscript;

import org.testng.annotations.Test;

public class Sample extends Base{
	@Test(priority=1)
	public void show() {
		System.out.println("show");
	}
	@Test(priority=2)
	public void display() {
		System.out.println("Display");
	}
}


