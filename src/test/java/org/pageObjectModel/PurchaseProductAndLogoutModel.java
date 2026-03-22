package org.pageObjectModel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.interfaceElements.PurchaseProductAndLogoutElements;
import com.reusableClass.BaseClass;
import com.utility.FileReaderManager;

public class PurchaseProductAndLogoutModel extends BaseClass implements PurchaseProductAndLogoutElements{
	@FindBy(xpath = clickonPlaceOrderButton_xpath) //@FindBy - findElementBy method
	private WebElement clickonPlaceOrderButton;
	@FindBy(id = enterInputonName_id)
	private WebElement enterInputonName;
	@FindBy(id = enterInputonCountry_id)
	private WebElement enterInputonCountry;
	@FindBy(id = enterInputonCity_id)
	private WebElement enterInputonCity;
	@FindBy(id = enterInputonCreditCard_id)
	private WebElement enterInputonCreditCard;
	@FindBy(id = enterInputonMonth_id)
	private WebElement enterInputonMonth;
	@FindBy(id = enterInputonyear_id)
	private WebElement enterInputonyear;
	@FindBy(xpath = clickOnPurchaseButton_xpath)
	private WebElement clickOnPurchaseButton;
	@FindBy(xpath = clickOnOKButton_xpath)
	private WebElement clickOnOKButton;
	@FindBy(xpath = closePlaceOrderPopup_xpath)
	private WebElement closePlaceOrderPopup;
	@FindBy(xpath = clickonLogoutButton_xpath)
	private WebElement clickonLogoutButton;

	//Constructor - Should be in class name
	public PurchaseProductAndLogoutModel() {
		PageFactory.initElements(driver, this);
	}
	FileReaderManager reader = new FileReaderManager();
	public void getPurchaseProductAndLogout() throws InterruptedException {
		//sign up
		implicitWait(10000);
		ClickElement(clickonPlaceOrderButton);
		inputPassing(enterInputonName, reader.getDataproperty("Name"));
		inputPassing(enterInputonCountry, reader.getDataproperty("Country"));
		inputPassing(enterInputonCity, reader.getDataproperty("CITY"));
		inputPassing(enterInputonCreditCard, reader.getDataproperty("CreditCard"));
		inputPassing(enterInputonMonth, reader.getDataproperty("month"));
		inputPassing(enterInputonyear, reader.getDataproperty("year"));
		ClickElement(clickOnPurchaseButton);
		StaticWait(5000);
		takeScreenshot("PurchasedProduct");
		ClickElement(clickOnOKButton);
		ClickElement(closePlaceOrderPopup);
		StaticWait(3000);
		ClickElement(clickonLogoutButton);
		terminateBrowser();
	}
}
