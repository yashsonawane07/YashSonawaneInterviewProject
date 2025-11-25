package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.Base;

public class LoginPagePOM extends Base {
	 
@FindBy(xpath="//input[@id=\"UserName\"]") private WebElement inputUserName;
@FindBy(xpath="//input[@id=\"Password\"]") private WebElement inputPassword;
@FindBy(xpath="//button[@id=\"btnLogin\"]") private WebElement btnSignIn;
@FindBy(xpath="//label[contains(text(),\"Remember Me\")]/span") private WebElement checkBoxRememberMe;

//	public LoginPagePOM(WebDriver driver)
//	{
//		PageFactory.initElements(driver, this);
//	}
	public LoginPagePOM(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void enterUserName(String userName)
	{
		inputUserName.sendKeys(userName);
	}
	public void enterPassword(String password)
	{
		inputPassword.sendKeys(password);
	}
	public void clickSignIn()
	{
		btnSignIn.click();
	}
	
	public void clickCheckBoxRememberMe()
	{
		checkBoxRememberMe.click();
	}
	
	public String validateURL() {
		String actualURL="";
		actualURL=driver.getCurrentUrl();
		return actualURL;
	}
	
}
