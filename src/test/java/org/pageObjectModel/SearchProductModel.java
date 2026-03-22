package org.pageObjectModel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.interfaceElements.SearchProductElements;
import com.reusableClass.BaseClass;
import com.utility.FileReaderManager;

public class SearchProductModel extends BaseClass implements SearchProductElements{
	@FindBy(xpath = clickLaptopCategory_xpath) //@FindBy - findElementBy method
	private WebElement clickLaptopCategory;
	@FindBy(xpath = clickSonyVaioi5Laptop_xpath)
	private WebElement clickSonyVaioi5Laptop;
	

	//Constructor - Should be in class name
	public SearchProductModel() {
		PageFactory.initElements(driver, this);
	}
	FileReaderManager reader = new FileReaderManager();
	public void getSearchProduct() throws InterruptedException {
		//sign up
		implicitWait(5000);
		ClickElement(clickLaptopCategory);
		ClickElement(clickSonyVaioi5Laptop);
	}
}
