package com.pagefactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MasterPageFactory {

	public MasterPageFactory(WebDriver driver){
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath = "//*[@class='fa fa-lock']")
	private WebElement mainPageLoginBtn;
	
	@FindBy(xpath = "(//*[@type='email'])[1]")
	private WebElement email;
	
	@FindBy(xpath = "//*[@type='password']")
	private WebElement password;
	
	@FindBy(xpath = "(//*[@type='submit'])[1]")
	private WebElement loginBtn;
	
	@FindBy(xpath = "//*[text() = ' Logout']")
	private WebElement logoutBtn;

	public WebElement getMainPageLoginBtn() {
		return mainPageLoginBtn;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}

	public WebElement getLogoutBtn() {
		return logoutBtn;
	}
	
	
}
