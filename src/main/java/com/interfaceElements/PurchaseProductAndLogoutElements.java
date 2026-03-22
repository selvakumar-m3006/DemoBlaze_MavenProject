package com.interfaceElements;

public interface PurchaseProductAndLogoutElements {
		//Purchase product and logout
		String clickonPlaceOrderButton_xpath="//button[text()='Place Order']";
		String enterInputonName_id="name";
		String enterInputonCountry_id="country";
		String enterInputonCity_id="city";
		String enterInputonCreditCard_id="card";
		String enterInputonMonth_id="month";
		String enterInputonyear_id="year";
		String clickOnPurchaseButton_xpath="//button[@onclick='purchaseOrder()']";
		String clickOnOKButton_xpath="//button[text()='OK']";
		String closePlaceOrderPopup_xpath="(//button[text()='Close'])[3]";
		String clickonLogoutButton_xpath="//a[text()='Log out']";
}
