package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.ecommerce.base.BasePage;
import com.ecommerce.utils.WaitUtils;

public class CartPage extends BasePage {


	
	public CartPage(WebDriver driver) {
	      super(driver);
	}
	
	
	
	By productName = By.className("inventory_item_name");
	
	public String getProductName() {
		
		WaitUtils wait = new WaitUtils(driver);
		return wait.waitForElement(productName).getText();
	}
}
