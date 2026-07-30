package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.ecommerce.base.BasePage;
import com.ecommerce.utils.WaitUtils;

public class CheckoutPage extends BasePage {

	
	public CheckoutPage(WebDriver driver) {
		super (driver);
		}
	
	//Locators
	By checkoutButton = By.id("checkout");
	By firstname = By.id("first-name");
	By lastname = By.id("last-name");
	By postalCode = By.id("postal-code");
	By continuebutton = By.id("continue");
	
	WaitUtils wait = new WaitUtils(driver);
	
	// click Checkout
	public void clickCheckout() {
		wait.waitForClickable(checkoutButton).click();
	}
	
 

    // Enter customer information
	public void enterCustomerDetails(String fName,String lName,String zip) {
		wait.waitForElement(firstname).sendKeys(fName);
		wait.waitForElement(lastname).sendKeys(lName);
		wait.waitForElement(postalCode).sendKeys(zip);
		wait.waitForElement(continuebutton).click();
	}
	
}
