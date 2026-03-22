package com.pageObjectManager;

import org.pageObjectModel.AddProductToCartModel;
import org.pageObjectModel.LoginPageModel;
import org.pageObjectModel.PurchaseProductAndLogoutModel;
import org.pageObjectModel.SearchProductModel;

import com.utility.FileReaderManager;

public class PageObjectManager {
	private static PageObjectManager manager; // manager = new PageObjectManager();
	private LoginPageModel login;
	private SearchProductModel searchProduct;
	private AddProductToCartModel addProductToCart;
	private PurchaseProductAndLogoutModel purchaseProductAndLogout;
	private FileReaderManager reader;
	
	private PageObjectManager() {
		
	}
	public static PageObjectManager getPageObjectManager() {
		if(manager==null) {
			manager = new PageObjectManager();
		}
		return manager;
	}
	public FileReaderManager getFileReaderManager() {
		if(reader==null) {
			reader = new FileReaderManager();
		}
		return reader;
	}
	public LoginPageModel getLoginPageManager() {
		if(login==null) {
			login = new LoginPageModel();
		}
		return login;
	}
	public SearchProductModel getSearchProductManager() {
		if(searchProduct==null) {
			searchProduct = new SearchProductModel();
		}
		return searchProduct;
	}
	public AddProductToCartModel getAddProductToCartManager() {
		if(addProductToCart==null) {
			addProductToCart = new AddProductToCartModel();
		}
		return addProductToCart;
	}
	public PurchaseProductAndLogoutModel getPurchaseProductAndLogoutManager() {
		if(purchaseProductAndLogout==null) {
			purchaseProductAndLogout = new PurchaseProductAndLogoutModel();
		}
		return purchaseProductAndLogout;
	}
}
