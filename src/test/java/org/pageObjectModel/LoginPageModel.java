package org.pageObjectModel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.interfaceElements.LoginPageElements;
import com.reusableClass.BaseClass;
import com.utility.FileReaderManager;

public class LoginPageModel extends BaseClass implements LoginPageElements{
	/* @FindBy( name_Locator)
	   private WebElement ref.name; */
//	@FindBy(css = signUpLinkButton_css) //@FindBy - findElementBy method
//	private WebElement clickSignUpLinkButton;
//	@FindBy(id = signupUsername_id)
//	private WebElement EnterUsername;
//	@FindBy(xpath = signupPassword_xpath)
//	private WebElement EnterPassword;
//	@FindBy(xpath = signupButton_xpath)
//	private WebElement ClickOnSignUpButton;
//	@FindBy(xpath = closeSignUpPopup_xpath)
//	private WebElement closeSignupPopup;
	@FindBy(xpath = loginLinkButton_xpath)
	private WebElement clickLoginLinkButton;
	@FindBy(css = LoginUsername_css)
	private WebElement EnterLoginUsername;
	@FindBy(css = LoginPassword_css)
	private WebElement EnterLoginPassword;
	@FindBy(xpath = Loginbutton_xpath)
	private WebElement ClickOnLoginButton;

	//Constructor - Should be in class name
	public LoginPageModel() {
		PageFactory.initElements(driver, this);
	}
	FileReaderManager reader = new FileReaderManager();
	public void getSignupAndLogin() throws InterruptedException {
		//sign up
		implicitWait(5000);
//		ClickElement(clickSignUpLinkButton);
//		inputPassing(EnterUsername, reader.getDataproperty("demoUser"));
//		inputPassing(EnterPassword, reader.getDataproperty("demoPassword"));
//		ClickElement(ClickOnSignUpButton);
//		alerts("dismiss");
//		ClickElement(closeSignupPopup);
//		StaticWait(3000);
		//login
		//explicitWait(ClickOnLoginButton, 10000, "elementVisible", null);
		ClickElement(clickLoginLinkButton);
		inputPassing(EnterLoginUsername, reader.getDataproperty("demoUser"));
		inputPassing(EnterLoginPassword, reader.getDataproperty("demoPassword"));
		ClickElement(ClickOnLoginButton);
		StaticWait(5000);
		takeScreenshot("demoBlazelogin");
		validation(welcomename_id, welcomename_id);
	}

}
