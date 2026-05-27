package PlaywrightTest001;

import org.testng.annotations.Test;

import base.BaseTest;

public class BasicTest extends BaseTest{

	@Test
	public void verifytest() {
		
		page.navigate("https://opensource-demo.orangehrmlive.com/");
		
		// Optional coockies handles 
		
//		if(page.isVisible("")) {
//			
//			page.click("");
//		}
	System.out.println("orange Hrm page open succesfully");
	System.out.println(page.title());
	}
}
