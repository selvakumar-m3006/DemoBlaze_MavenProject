package org.pageObjectModel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.interfaceElements.AddProductToCartElements;
import com.reusableClass.BaseClass;
import com.utility.FileReaderManager;

public class AddProductToCartModel extends BaseClass implements AddProductToCartElements{
	@FindBy(xpath = addToCart_xpath) //@FindBy - findElementBy method
	private WebElement addToCart;
	@FindBy(id = clickonCartLinkButton_id)
	private WebElement clickonCartLinkButton;

	//Constructor - Should be in class name
	public AddProductToCartModel() {
		PageFactory.initElements(driver, this);
	}
	FileReaderManager reader = new FileReaderManager();
	public void getAddProductToCart() throws InterruptedException {
		//sign up
		implicitWait(5000);
		ClickElement(addToCart);
		ClickElement(clickonCartLinkButton);
		StaticWait(5000);
		takeScreenshot("cartItems");
	}
}
