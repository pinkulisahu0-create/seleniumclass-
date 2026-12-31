package com.lifeshield.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.Reporter;

import utility.BasePage;

public class CustomerPage extends BasePage
{
	@FindBy(id = "firstName")
	private WebElement firstname;

	@FindBy(id = "lastName")
	private WebElement lastname;

	@FindBy(id = "dob")
	private WebElement dob;

	@FindBy(id = "mobile")
	private WebElement mobileNumber;

	@FindBy(id = "email")
	private WebElement emailAddress;

	@FindBy(id = "pan")
	private WebElement pan;

	@FindBy(id = "riskClass")
	private WebElement occupationRiskClass;

	@FindBy(id = "annualIncome")
	private WebElement annualIncome;

	@FindBy(id = "addressState")
	private WebElement residentialAddress;

	@FindBy(id = "alternateContact")
	private WebElement alternateNotes;

	@FindBy(xpath = "//form[@id='customerForm']//button[text()='Save Customer']")
	private WebElement saveCustomer;

	@FindBy(xpath = "//table[@id='customerTable']/tbody/tr/td[2]")
	private List<WebElement> customerList;

	private String expectedFullName;

	public CustomerPage(WebDriver driver)
	{
		super(driver);
	}

	public void addCustomer(String[] str)
	{
		expectedFullName = str[0] + " " + str[1];

		wait.until(ExpectedConditions.visibilityOf(firstname));
		firstname.clear();
		firstname.sendKeys(str[0]);

		wait.until(ExpectedConditions.visibilityOf(lastname));
		lastname.clear();
		lastname.sendKeys(str[1]);

		wait.until(ExpectedConditions.visibilityOf(dob));
		dob.clear();
		dob.sendKeys(str[2]);

		List<WebElement> genderDropdown = driver.findElements(By.id("gender"));
		if (!genderDropdown.isEmpty() && genderDropdown.get(0).getTagName().equalsIgnoreCase("select"))
		{
			wait.until(ExpectedConditions.visibilityOf(genderDropdown.get(0)));
			selectVisibleTextFromDropdown(genderDropdown.get(0), str[3]);
		}
		else
		{
			WebElement genderRadio = driver.findElement(
					By.xpath("//input[@name='gender' and @value='" + str[3] + "']"));
			safeClick(genderRadio);
		}

		wait.until(ExpectedConditions.visibilityOf(mobileNumber));
		mobileNumber.clear();
		mobileNumber.sendKeys(str[4]);

		wait.until(ExpectedConditions.visibilityOf(emailAddress));
		emailAddress.clear();
		emailAddress.sendKeys(str[5]);

		wait.until(ExpectedConditions.visibilityOf(pan));
		pan.clear();
		pan.sendKeys(str[6]);

		wait.until(ExpectedConditions.visibilityOf(occupationRiskClass));
		selectVisibleTextFromDropdown(occupationRiskClass, str[7]);

		wait.until(ExpectedConditions.visibilityOf(annualIncome));
		annualIncome.clear();
		annualIncome.sendKeys(str[8]);

		wait.until(ExpectedConditions.visibilityOf(residentialAddress));
		residentialAddress.clear();
		residentialAddress.sendKeys(str[9]);

		wait.until(ExpectedConditions.visibilityOf(alternateNotes));
		alternateNotes.clear();
		alternateNotes.sendKeys(str[10]);

		safeClick(saveCustomer);
	}

	public void addCustomerValidate()
	{
		wait.until(ExpectedConditions.visibilityOfAllElements(customerList));
		boolean isAdded = false;
		for (WebElement ele : customerList)
		{
			if (ele.getText().trim().equalsIgnoreCase(expectedFullName))
			{
				isAdded = true;
				break;
			}
		}
		Assert.assertTrue(isAdded, "Customer was NOT added: " + expectedFullName);
		Reporter.log("PASS: Customer added -> " + expectedFullName, true);
	}
}