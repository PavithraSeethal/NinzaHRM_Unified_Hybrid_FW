package com.hrm.ninjahrm.webdriverutility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebdriverUtility {
	
	public void maximizeWindow(WebDriver driver) {
        driver.manage().window().maximize();
    }
	
	public void waitForPageTOLoad(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}

	public void waitForElementVisible(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	public void waitForElementToBeClickable(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	

	public void switchToNewBrowserBasedOnURL(WebDriver driver, String partialURL) {
		Set<String> allWindows = driver.getWindowHandles();
		Iterator<String> itr = allWindows.iterator();
		while (itr.hasNext()) {
			String window = itr.next();
			driver.switchTo().window(window);
			String currentUrl = driver.getCurrentUrl();
			if (currentUrl.contains(partialURL)) {
				break;
			}
		}
	}

	public void switchToNewBrowserBasedOnTitle(WebDriver driver, String partialtitle) {
		Set<String> allWindows = driver.getWindowHandles();
		Iterator<String> itr = allWindows.iterator();
		while (itr.hasNext()) {
			String window = itr.next();
			driver.switchTo().window(window);
			String title = driver.getTitle();
			if (title.contains(partialtitle)) {
				break;
			}
		}
	}

	public void selectByVisibleText(WebElement element, String text) {
		Select s = new Select(element);
		s.selectByVisibleText(text);
	}

	public void selectByValue(WebElement element, String value) {
		Select s = new Select(element);
		s.selectByValue(value);
	}

	public void selectByIndex(WebElement element, int index) {
		Select s = new Select(element);
		s.selectByIndex(index);
	}
	
	public void AcceptAlertPopUp(WebDriver driver) {
		Alert alert = driver.switchTo().alert();
		alert.accept();
	}
	public void DismissAlertPopUp(WebDriver driver) {
		Alert alert = driver.switchTo().alert();
		alert.dismiss();
	}
	public void getAlertPopUpText(WebDriver driver) {
		Alert alert = driver.switchTo().alert();
		alert.getText();
	}
	
	public void writeTextToAlertPopUp(WebDriver driver,String text) {
		Alert alert = driver.switchTo().alert();
		alert.sendKeys(text);
	}
	
	
	public void moveToElementMouseAction(WebDriver driver,WebElement element) {
		Actions a= new Actions(driver);
		a.moveToElement(element).perform();
	}
	
	public void scrollToElementMouseAction(WebDriver driver,WebElement element) {
		Actions a= new Actions(driver);
		a.scrollToElement(element).click().build().perform();;
	}
	
	public void toPerformDoubleClick(WebDriver driver,WebElement element) {
		Actions a= new Actions(driver);
		a.doubleClick(element).perform();
	}
	
	public void toPerformRightClick(WebDriver driver,WebElement element) {
		Actions a= new Actions(driver);
		a.contextClick(element).perform();
	}
	
	public void toDragAndDrop(WebDriver driver,WebElement element1,WebElement element2) {
		Actions a= new Actions(driver);
		a.dragAndDrop(element1, element2).perform();
	}
	
	public void toTakeScreenshot(WebDriver driver,String path) throws IOException
	{
		TakesScreenshot ts	=(TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest=new File(path);
		 FileHandler.copy(src, dest);
	}
	
	public void toClickUsingJS(WebDriver driver,WebElement ele)
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();",ele);
	}
	
	public void scrollToElementUsingJS(WebDriver driver, WebElement element)
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true);",element);
	}
	
	public void scrollUpJS(WebDriver driver)
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollTo(0,0);");
	}
		
	
	public void switchToFrameByIndex(WebDriver driver,int index)
	{
		driver.switchTo().frame(index);
	}
	
	public void switchToFrameByNameOrId(WebDriver driver, String nameOrId)
	{
		driver.switchTo().frame(nameOrId);
	}
	
	public void switchToFrameByElement(WebDriver driver, WebElement element)
	{
		driver.switchTo().frame(element);
	}
	
	public void switchToDefaultContent(WebDriver driver)
	{
		driver.switchTo().defaultContent();
	}
}
