package com.interfaceElements;

public interface LoginPageElements {
	//Datatype ElementRef.name_Locator="AttributeValue";
	//Signup
	String signUpLinkButton_css = "#signin2";
	String signupUsername_id = "sign-username";
	String signupPassword_xpath = "(//input[@type='password'])[1]";
	String signupButton_xpath = "//button[text()='Sign up']";
	String closeSignUpPopup_xpath = "(//button[text()='Close'])[2]";
	//login
	String loginLinkButton_xpath = "//a[text()='Log in']";
	String LoginUsername_css= "#loginusername";
	String LoginPassword_css= "#loginpassword";
	String Loginbutton_xpath= "//button[@onclick='logIn()']";
	//welcome name text
	String welcomename_id= "nameofuser";
}
