package com.demoBlazeRunner;

import com.pageObjectManager.PageObjectManager;
import com.reusableClass.BaseClass;

public class demoBlazeTestRunner extends BaseClass{
	public static void main(String[] args) throws InterruptedException {
		LaunchBrowser(PageObjectManager.getPageObjectManager().getFileReaderManager().getDataproperty("chrome"));
		LaunchURL(PageObjectManager.getPageObjectManager().getFileReaderManager().getDataproperty("demoBlazeUrl")); 
		PageObjectManager.getPageObjectManager().getLoginPageManager().getSignupAndLogin();
		PageObjectManager.getPageObjectManager().getSearchProductManager().getSearchProduct();
		PageObjectManager.getPageObjectManager().getAddProductToCartManager().getAddProductToCart();
		PageObjectManager.getPageObjectManager().getPurchaseProductAndLogoutManager().getPurchaseProductAndLogout();
		System.out.println("PASS : Executed successfully");
		}
}
