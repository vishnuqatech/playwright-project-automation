package pages;


import com.microsoft.playwright.Page;

public class LoginPage   {

	private final Page page;

	// Locators

	private final String usernameInput="input[name='username']";
	private final String passwordInput="input[name='password']";
	private final String loginbutton ="button[type='submit']";

	public LoginPage(Page page) {

		this.page=page;
	}


	public void navigatepage(String url) {

		page.navigate("https://opensource-demo.orangehrmlive.com/");
	}

	public void enterusername(String username) {

		page.fill(usernameInput, username);
	}

	public void enterpassword(String password) {

		page.fill(passwordInput, password);

	}

	public void ClickLoginButton() {

		page.click(loginbutton);


	}



	public HomePage login(String username, String password) {
		enterusername(username);
		enterpassword(password);
		ClickLoginButton();
		return new HomePage(page); // works if HomePage has proper constructor


	}

}
