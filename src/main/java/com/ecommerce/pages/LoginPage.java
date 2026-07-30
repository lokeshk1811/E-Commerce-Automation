package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.ecommerce.base.BasePage;
import com.ecommerce.utils.WaitUtils;

public class LoginPage extends BasePage {


    public LoginPage(WebDriver driver) {

        super(driver);

    }

    By username = By.id("user-name");

    By password = By.id("password");

    By loginButton = By.id("login-button");

    public void login(String user, String pass) {

    	WaitUtils wait = new WaitUtils(driver);
        wait.waitForElement(username).sendKeys(user);

        wait.waitForElement(password).sendKeys(pass);

        driver.findElement(loginButton).click();

    }

}
 
    

