package com.shoppersstack.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	@FindBy(id = "Email")
	private WebElement emailTxtBox;
	
	@FindBy(id = "Password")
	private WebElement pwdTxtBox;
	
	@FindBy(id = "Login")
	private WebElement loginBtn;
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void setLogin(String email, String password) {
		emailTxtBox.sendKeys(email);
		pwdTxtBox.sendKeys(password);
		loginBtn.click();
	}
}
