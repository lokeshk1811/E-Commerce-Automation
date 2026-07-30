package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.ecommerce.base.BasePage;
import com.ecommerce.utils.WaitUtils;

public class ProductPage extends BasePage {

	
	
	public ProductPage(WebDriver driver) {
		super(driver);
		//this.driver = driver;
		
	}
	
	WaitUtils wait = new WaitUtils(driver);
		
		
		//Locator
		By addBackpack = By.id("add-to-cart-sauce-labs-backpack");
		By cartIcon = By.className("shopping_cart_link");
		
	    // Add product to cart
		public void addBackpackToCart() {
			
			WaitUtils wait = new WaitUtils(driver);
			
			
			wait.waitForClickable(addBackpack).click();
		}
		
		// open cart
		public void openCart() {
			wait.waitForClickable(cartIcon).click();
		}
				
				
				
				
				
				
				
				
				
				
				
	
}
