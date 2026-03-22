package com.reusableClass;


import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import junit.framework.Assert;

public abstract class BaseClass {
	public static WebDriver driver;
	protected static void LaunchBrowser(String browsername) {
		try {
			if(browsername.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();
			}
			else if(browsername.equalsIgnoreCase("Firefox")) {
				driver = new FirefoxDriver();
			}
			else if(browsername.equalsIgnoreCase("Edge")) {
				driver = new EdgeDriver();
			}
			else if(browsername.equalsIgnoreCase("Firefox")) {
				driver = new FirefoxDriver();
			}
			driver.manage().window().maximize();
		} catch (Exception e) {
			e.printStackTrace(); 
		}
	}
	protected static void LaunchURL(String URL) {
		try {
			driver.get(URL);
		} catch (Exception e) {

		}
	}
	protected static void alerts(String type) {
		try {
			Alert alert = driver.switchTo().alert();
			if(type.equalsIgnoreCase("accept")) {
				alert.accept();
			}
			else if(type.equalsIgnoreCase("dismiss")) {
				alert.dismiss();
			}
		} catch (Exception e) {

		}
	}
	protected static void promptAlert(String prompt, String value) {
		try {
			Alert alert = driver.switchTo().alert();
			alert.sendKeys(prompt);
			if(value.equalsIgnoreCase("Accept")) {
				alert.accept();
			}
			else if(value.equalsIgnoreCase("Dismiss")) {
				alert.dismiss();
			}
			alert.accept();
		} catch (Exception e) {

		}
	}
	public static void implicitWait(int milliseconds) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(milliseconds));
	}
	protected static void explicitWait(WebElement element, int milliseconds, String type, By locator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(milliseconds));
		if(type.equalsIgnoreCase("elementVisible")) {
			wait.until(ExpectedConditions.visibilityOf(element));
		}
		else if(type.equalsIgnoreCase("clickable")) {
			wait.until(ExpectedConditions.elementToBeClickable(element));
		}
		else if(type.equalsIgnoreCase("selected")) {
			wait.until(ExpectedConditions.elementToBeSelected(element));
		}
		else if(type.equalsIgnoreCase("presence")) {
			wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
		}
		else if(type.equalsIgnoreCase("visibility of element")) {
			wait.until(ExpectedConditions.visibilityOfElementLocated((locator)));
		}
	}
	protected static void isSelected(WebElement element) {
		boolean selected = element.isSelected();
		System.out.println(selected);
	}
	protected static void isEnabled(WebElement element) {
		boolean enabled = element.isEnabled();
		System.out.println(enabled);
	}
	protected static void isDisplayed(WebElement element) {
		boolean displayed = element.isDisplayed();
		System.out.println(displayed);
	}
	protected static void inputPassing(WebElement element, String value) {
		try {
			element.sendKeys(value);
		} catch (Exception e) {

		}
	}
	protected static void getText(WebElement element) {
		try {
			element.getText();
			System.out.println(element.getText());
		} catch (Exception e) {

		}
	}
	protected static void getDOMText(WebElement element, String name) {
		try {
			element.getDomProperty(name);
			System.out.println(element.getDomProperty(name));
		} catch (Exception e) {

		}
	}	
	protected static void getOptions(WebElement element) {
		Select select  = new Select(element);
		List<WebElement> options = select.getOptions();
		System.out.println(options);
	}
	protected static void getFirstSelectedOption(WebElement element) {
		Select select  = new Select(element);
		WebElement firstSelectedOption = select.getFirstSelectedOption();
		System.out.println(firstSelectedOption);
	}
	protected static void getAllSelectedOptions(WebElement element) {
		Select select  = new Select(element);
		List<WebElement> allSelectedOptions = select.getAllSelectedOptions();
		System.out.println(allSelectedOptions);
	}
	protected static void isMultiple(WebElement element) {
		Select select  = new Select(element);
		boolean isMultipleDropdown = select.isMultiple();
		System.out.println(isMultipleDropdown);
	}
	protected static void ClickElement(WebElement element) {
		try {
			element.click();
		} catch (Exception e) {

		}
	}
	protected static void actionMethods(WebElement element, String type) {
		try {
			Actions action = new Actions(driver);
			if(type.equalsIgnoreCase("click")) {
				action.click(element).perform();
			}
			else if(type.equalsIgnoreCase("doubleclick")) {
				action.doubleClick(element).perform();
			}
			else if(type.equalsIgnoreCase("rightclick")) {
				action.contextClick(element).perform();
			}
			else if(type.equalsIgnoreCase("movetoElement")) {
				action.moveToElement(element).perform();
			}
		} catch (Exception e) {

		}
	}
	protected static void SelectDropdownMethods(WebElement element, String type, String value) {
		try {
			Select select = new Select(element);
			if(type.equalsIgnoreCase("value")) {
				select.selectByValue(value);
			}
			else if(type.equalsIgnoreCase("index")) {
				select.selectByIndex(Integer.parseInt(value));
			}
			else if(type.equalsIgnoreCase("visibletext")) {
				select.selectByVisibleText(value);
			}
		} catch (NumberFormatException e) {

		}
	}
	protected static void StaticWait(int seconds) {
		try {
			Thread.sleep(seconds);
		} catch (InterruptedException e) {

		}
	}
	protected static void robotMethods(String type) {
		try {
			Robot robot = new Robot();
			if(type.equalsIgnoreCase("enter")) {
				robot.keyPress(KeyEvent.VK_ENTER);
				robot.keyRelease(KeyEvent.VK_ENTER);
			}
			else if(type.equalsIgnoreCase("clear")) {
				robot.keyPress(KeyEvent.VK_CLEAR);
				robot.keyRelease(KeyEvent.VK_CLEAR);
			}
			else if(type.equalsIgnoreCase("tab")) {
				robot.keyPress(KeyEvent.VK_TAB);
				robot.keyRelease(KeyEvent.VK_TAB);
			}
			else if(type.equalsIgnoreCase("esc")) {
				robot.keyPress(KeyEvent.VK_ESCAPE);
				robot.keyRelease(KeyEvent.VK_ESCAPE);
			}
		} catch (AWTException e) {

		}
	}
	protected static void terminateBrowser() {
		try {
			driver.quit();
		} catch (Exception e) {

		}
	}
	protected static void closeCurrentPage() {
		try {
			driver.close();
		} catch (Exception e) {

		}
	}
	protected static void navigateToMethod(String navigateURL) {
		try {
			driver.navigate().to(navigateURL);
		} catch (Exception e) {

		}
	}
	protected static void navigationMethods(String type) {
		if(type.equalsIgnoreCase("back")) {
			driver.navigate().back();
		}
		else if(type.equalsIgnoreCase("forward")) {
			driver.navigate().forward();
		}
		else if(type.equalsIgnoreCase("refresh")) {
			driver.navigate().refresh();
		}
	}
	protected static void getTitleOfPage() {
		try {
			String title = driver.getTitle();
			System.out.println("Print page title "+title);
		} catch (Exception e) {

		}
	}
	protected static void getCurrentURLOfPage() {
		try {
			String currentURL = driver.getCurrentUrl();
			System.out.println("Print current URL of page "+currentURL);
		} catch (Exception e) {

		}
	}
	protected static void javaScriptExecutor(WebElement element, String type) {
		try {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			if(type.equalsIgnoreCase("scroll into view")) {
				js.executeAsyncScript("arguments[0].scrollIntoView(true);", element);
				if(type.equalsIgnoreCase("Scroll down")) {
					js.executeScript("window.scrollBy(0, 500)");
				}
				else if(type.equalsIgnoreCase("Scroll up")) {
					js.executeScript("window.scrollBy(0, -500)");
				}
				else if(type.equalsIgnoreCase("Send keys")) {
					js.executeScript("arguments[0].setAttribute('value','Selva');", element);
				}
				else if(type.equalsIgnoreCase("Click")) {
					js.executeScript("arguments[0].click()", element);
				}
			}
		} catch (Exception e) {

		}
	}
	protected static void WindowHandles(int windowid) {
		//window handle --> return type is String
		//windowHandles --> return type is Set<String>
		try {
			List<String> allwindow = new ArrayList(driver.getWindowHandles());
			driver.switchTo().window(allwindow.get(windowid));
		} catch (Exception e) {

		}
	}
	protected static void DeSelectDropdownMethods(WebElement element, String type, String value) {
		try {
			Select select = new Select(element);
			if(type.equalsIgnoreCase("value")) {
				select.deselectByValue(value);
			}
			else if(type.equalsIgnoreCase("index")) {
				select.selectByIndex(Integer.parseInt(value));
			}
			else if(type.equalsIgnoreCase("visibletext")) {
				select.deselectByVisibleText(value);
			}
		} catch (NumberFormatException e) {

		}
	}
	protected static String takeScreenshot(String testName) {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		String timestamp = new SimpleDateFormat("yyyy-MM-dd  HH_mm_ss").format(new Date());
		//String filePath = System.getProperty("E:\\Users\\selva\\eclipse-workspace\\DataDriven\\Screenshots" + testName + "_" + timestamp + ".png");   
		String filePath = "E:\\Users\\selva\\eclipse-workspace\\DemoBlaze\\Screenshots\\images" + testName + "_" + timestamp + ".png";
		try {
			FileUtils.copyFile(source, new File(filePath));
		} catch (IOException e) {
			System.out.println("Failed to save screenshot: " + e.getMessage());
		}
		return filePath;
	}
	protected static void validation(String actual, String expected) {
		try {
			Assert.assertEquals(actual, expected);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
