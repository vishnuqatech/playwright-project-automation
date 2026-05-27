package PlaywrightTest001;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class FirstTestss {

	public static void main(String[] args) {

		try(Playwright playright =Playwright.create())	 {

			Browser browser = playright.chromium()	.
					launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));

			Page page = browser.newPage();

			page.navigate("https://www.youtube.com/") ; 

			System.out.println(page.title());
			
			page.waitForTimeout(5000);
			
			browser.close();

		}


	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
