package stepDefinition;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.testng.Assert;

import base.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.LoginPagePOM;

public class LoginPage extends Base {
	LoginPagePOM loginPage;

//	LoginPagePOM loginPage=new LoginPagePOM(driver);
	public LoginPage() {
		loginPage = new LoginPagePOM(driver);
	}
	


	@When("User enters {string} as username")
	public void user_enters_as_username(String userName) {
		loginPage.enterUserName(userName);
	}

	@When("User enters {string} as password")
	public void user_enters_as_password(String psw) {
		loginPage.enterPassword(psw);
	}

	@When("User clicks on {string} button")
	public void user_clicks_on_button(String string) throws InterruptedException {
		loginPage.clickCheckBoxRememberMe();
		loginPage.clickSignIn();
		Thread.sleep(4000);
	}

	@When("User accept the change password alert")
	public void user_accept_the_change_password_alert() {
		Alert changePasswordAlert = driver.switchTo().alert();
		driver.switchTo().alert().accept();
	}

	@Then("User should launch on home page of Jala Academy web site")
	public void user_should_launch_on_home_page_of_jala_academy_web_site() {
		Assert.assertEquals("https://magnus.jalatechnologies.com/Home/Index", loginPage.validateURL());
	}
}
