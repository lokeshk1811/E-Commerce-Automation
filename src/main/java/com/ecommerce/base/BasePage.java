package com.ecommerce.base;

import org.openqa.selenium.WebDriver;


// Why BasePage?
// --> we avoid duplication

// WebDriver driver;
//public LoginPage(WebDriver driver){
  //  this.driver = driver;
//}

// Same code repeate in other class


public class BasePage {

	protected WebDriver driver;
	
	
	public BasePage(WebDriver driver) {
		this.driver = driver;
	}
}
