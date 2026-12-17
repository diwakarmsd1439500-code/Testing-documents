package TestNG;

import org.testng.annotations.Test;

public class Priority {

	@Test(priority=1)
	public void firstMethod() {
		System.out.println("this is 1st");
	}
	@Test(priority=2)
	public void secondMethod() {
		System.out.println("this is 2nd");
	}
	@Test(priority=3)
	public void thirdMethod() {
		System.out.println("this is 3rd");
	}
	@Test(priority=4)
	public void fourthMethod() {
		System.out.println("this is 4th");
	}
	@Test(priority=5)
	public void fifthMethod() {
		System.out.println("this is 5th");
	}
	@Test(priority=6)
	public void sixthMethod() {
		System.out.println("this is 6th");
	}
}
