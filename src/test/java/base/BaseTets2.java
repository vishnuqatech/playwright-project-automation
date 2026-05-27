package base;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BaseTets2 {

	public static void main (String[] args) {

		try(Playwright playwright=Playwright.create()){


			Browser browser=playwright.chromium().
					launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));

			Page page =browser.newPage();

			page.navigate("https://opensource-demo.orangehrmlive.com/");

			System.out.println("page title :"+ page.title());
			page.waitForTimeout(5000);



		}

	}
}
