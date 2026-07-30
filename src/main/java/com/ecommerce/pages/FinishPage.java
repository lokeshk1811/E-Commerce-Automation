package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.ecommerce.base.BasePage;
import com.ecommerce.utils.WaitUtils;

public class FinishPage extends BasePage {


    public FinishPage(WebDriver driver) {
        super(driver);
    }

    WaitUtils wait = new WaitUtils(driver);
    
    // Locators
    By finishButton = By.id("finish");
    By successMessage = By.className("complete-header");

    // Click Finish
    public void clickFinish() {

        wait.waitForClickable(finishButton).click();

    }

    // Get Success Message
    public String getSuccessMessage() {

        return wait.waitForElement(successMessage).getText();

    }

}