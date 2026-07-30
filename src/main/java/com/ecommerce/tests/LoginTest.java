package com.ecommerce.tests;

import com.ecommerce.base.BrowserSetup;
import com.ecommerce.pages.CartPage;
import com.ecommerce.pages.CheckoutPage;
import com.ecommerce.pages.FinishPage;
import com.ecommerce.pages.LoginPage;
import com.ecommerce.pages.ProductPage;
import com.ecommerce.utils.ConfigReader;
import com.ecommerce.utils.ScreenshotUtils;

public class LoginTest {

	
	public static void main(String[] args) {

	    BrowserSetup browser = new BrowserSetup();

	    browser.openBrowser();

	    ConfigReader config = new ConfigReader();

	    LoginPage loginPage = new LoginPage(browser.getDriver());

	    loginPage.login(
	            config.getProperty("username"),
	            config.getProperty("password"));

	    System.out.println("Login Successful");

	    ProductPage productPage = new ProductPage(browser.getDriver());

	    productPage.addBackpackToCart();

	    productPage.openCart();

	    CartPage cartPage = new CartPage(browser.getDriver());

	    String actualProduct = cartPage.getProductName();

	    String expectedProduct = "Sauce Labs Backpack";

	    if (actualProduct.equals(expectedProduct)) {

	        System.out.println("TEST PASSED");

	    } else {

	        System.out.println("TEST FAILED");

	    }

	    CheckoutPage checkout = new CheckoutPage(browser.getDriver());

	    checkout.clickCheckout();

	    checkout.enterCustomerDetails("Lukesh", "Kawde", "440001");

	    System.out.println("Customer details entered successfully.");

	    FinishPage finish = new FinishPage(browser.getDriver());

	    finish.clickFinish();

	    String actualMessage = finish.getSuccessMessage();

	    System.out.println(actualMessage);

	    // Capture Screenshot
	  //  ScreenshotUtils.captureScreenshot(browser.getDriver(), "LoginTest");

	    // Close Browser
	    browser.closeBrowser();
	}
	
	}
	
