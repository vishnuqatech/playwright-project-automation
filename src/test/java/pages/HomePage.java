package pages;

import com.microsoft.playwright.Page;

public class HomePage {
	private final Page page;
	
	// example header : dashboard header 
	
	private final String dashboard ="h6.oxd-text.oxd-text--h6.oxd-topbar-header-breadcrumb-module ";
	
	public HomePage(Page page) {
	this.page=page;
	
	}	

	
	public String getdashboardTitle() {
		return page.textContent(dashboard);
		
		
		
		
	}
	
	
	
}
