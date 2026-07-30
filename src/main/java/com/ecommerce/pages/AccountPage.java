package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import com.ecommerce.base.BasePage;

public class AccountPage extends BasePage {

	
	
	public AccountPage(WebDriver driver) {
		super(driver);
	}
	
	//Locators
	By mrTitle = By.id("id_gender1");
	
	By password = By.id("password");
	
	By day = By.id("days");
	
	By month = By.id("months");
	
	By year = By.id("years");
	
	By newsletter = By.id("newsletter");
	
	By specialOffers =
			By.id("optin");
	
	
	public void enterAccountInformation() {
		
		
		driver.findElement(mrTitle).click();
		
		driver.findElement(password).sendKeys("password@123");
		
		Select selectDay = new Select(driver.findElement(day));
		selectDay.selectByValue("10");
		
		
		Select selectMonth = new Select(driver.findElement(month));
		selectMonth.selectByValue("10");
		

		Select selectYear = new Select(driver.findElement(year));
		selectMonth.selectByValue("2010");
		
		driver.findElement(newsletter).click();
		
		driver.findElement(specialOffers).click();
	}
	
}
