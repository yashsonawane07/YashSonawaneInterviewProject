package pageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class HomePagePOM {
	@FindBy(xpath = "//ul[@id='MenusDashboard']//a[normalize-space(.)='Employee']")
	private WebElement lblEmployee;
	@FindBy(xpath = "//ul[@id='MenusDashboard']//a[normalize-space(.)='Employee']/..//a[contains(text(),\" Create \")]")
	private WebElement lblCreateNewEmployee;
	@FindBy(xpath = "//label[contains(text(),\"First Name\")]/..//input")
	private WebElement inputFirstName;
	@FindBy(xpath = "//label[contains(text(),\"Last Name\")]/..//input")
	private WebElement inputLastName;
	@FindBy(xpath = "//label[contains(text(),\"Email\")]/..//input")
	private WebElement inputEmail;
	@FindBy(xpath = "//label[contains(text(),\"Mobile\")]/..//input")
	private WebElement inputMobile;
	@FindBy(xpath = "//label[contains(text(),\"Date\")]/..//input")
	private WebElement inputDate;
	@FindBy(xpath = "//input[@id=\"rdbMale\"]")
	private WebElement radioMale;
	@FindBy(xpath = "//div[@class=\"col-md-12 form-group\"]/label/../textarea")
	private WebElement inputAddress;
	@FindBy(xpath = "//select[@id=\"CountryId\"]")
	private WebElement selectCountry;
	@FindBy(xpath = "//select[@id=\"CityId\"]")
	private WebElement selectCity;
	@FindBy(xpath = "//input[@id=\"chkSkill_1\"]")
	private WebElement checkboxAutomation;
	@FindBy(xpath = "//button[@type=\"button\" and contains(text(),\"Save\")]")
	private WebElement btnSave;

	@FindBy(xpath = "//ul[@id=\"MenusDashboard\"]//a[contains(text(),\" Search \")]")
	private WebElement lblSearchEmployee;
	@FindBy(xpath = "//input[@id=\"Name\"]")
	private WebElement lblSeachByName;
	@FindBy(xpath = "//input[@id=\"MobileNo\"]")
	private WebElement lblSearchByNumber;
	@FindBy(xpath = "//button[@id=\"btnSearch\"]")
	private WebElement lblSearchButton;
	@FindBy(xpath = "//td[text()=\"Yash\"]/..//td[text()=\"Sonawane\"]/..//a[contains(text(),\"Edit\")]")
	private WebElement lblEditButton;
	@FindBy(xpath = "//td[text()=\"Yash\"]/..//td[text()=\"Sonawane\"]/..//a[contains(text(),\"Delete\")]")
	private WebElement lblDeleteButton;
	@FindBy(xpath = "//td[text()=\"Yash\"]")
	private WebElement tableFirstName;
	@FindBy(xpath = "//td[text()=\"Yash\"]/..//td[text()=\"Sonawane\"]")
	private WebElement tableLastName;
	@FindBy(xpath = "//button[@type=\"button\" and contains(text(),\"Yes\")]")
	private WebElement btnYesDelete;
	@FindBy(xpath = "//td[text()=\"Yash\"]/..//td[text()=\"Sonawane\"]/..//td[text()=\"9876543211\"]")
	private WebElement tableMobileNumber;
	@FindBy(xpath = "//button[@type=\"button\" and contains(text(),\"Update\")]")
	private WebElement updateForm;
	
	
	

	public HomePagePOM(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public void selectEmployee() {
		lblEmployee.click();
	}

	public Boolean createNewEmployee() {
		Boolean status = true;
		if (lblCreateNewEmployee.isDisplayed()) {
			status = true;
		} else {
			status = false;
		}

		lblCreateNewEmployee.click();
		return status;
	}

	public void createNewEmployeeClick() {
		lblCreateNewEmployee.click();
	}

	public void enterFirstName(String firstName) {
		inputFirstName.sendKeys(firstName);
	}

	public void enterLastName(String lastName) {
		inputLastName.sendKeys(lastName);
	}

	public void enterEmail(String email) {
		inputEmail.sendKeys(email);
	}

	public void enterMobileNumber(String mobileNumber) throws InterruptedException {
		inputMobile.clear();
		Thread.sleep(2000);
		inputMobile.sendKeys(mobileNumber);
	}

	public void enterDOB(String inputDate) {
		inputMobile.sendKeys(inputDate);
	}

	public void selectMale() {
		radioMale.click();
	}

	public void enterAddress(String address) {
		inputAddress.sendKeys(address);
	}

	public void selectCountry() {
		Select s = new Select(selectCountry);
		s.selectByVisibleText("India");
	}

	public void selectCity() {
		Select s = new Select(selectCity);
		s.selectByVisibleText("Pune");
	}

	public void selectSkill() {
		checkboxAutomation.click();
	}

	public void clickSave() {
		btnSave.click();
	}

	public void clickSearchEmployee() {
		lblSearchEmployee.click();
	}

	public void SeachByName(String name) {
		lblSeachByName.sendKeys(name);
	}

	public void lblSearchByNumber(String Number) {
		lblSearchByNumber.sendKeys(Number);
	}

	public void SearchButton() {
		lblSearchButton.click();
	}

	public void EditClick() {
		lblEditButton.click();
	}

	public void DeleteButton() {
		lblDeleteButton.click();
	}

	public Boolean firstNameDisplayed() {
		Boolean isDisplayed=true;
		if(tableFirstName.isDisplayed()) {
			isDisplayed=true;
			System.out.println("First name displayed successfully");
		}
		else {
			isDisplayed=false;
			System.out.println("First name not displayed ");

		}
		return isDisplayed;
	}

	public Boolean lastNameDisplayed() {
		Boolean isDisplayed=true;
		if(tableLastName.isDisplayed()) {
			isDisplayed=true;
		}
		else {
			isDisplayed=false;
		}
		return isDisplayed;
	}
	public void clickYesDelete() {
		btnYesDelete.click();
	}
	
	public Boolean verifyUpdateNumber(String expNumber) {
		Boolean isEqual=true;
		String actNumber=tableMobileNumber.getText();
		if(actNumber.equals(expNumber)) {
			isEqual=true;
			System.out.println("Mobile Number Updated Successfully");
		}
		else {
			isEqual=false;
			System.out.println("Mobile Number not Updated");

		}
		return isEqual;
	}
	
	public void updateForm(WebDriver driver) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollIntoView(true);", updateForm);
		updateForm.click();
	}

}
