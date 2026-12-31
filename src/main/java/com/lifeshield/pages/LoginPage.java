package com.lifeshield.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import utility.BasePage;

public class LoginPage extends BasePage
{
	@FindBy(xpath = "//button[text()='Insurance Advisor (IRDAI IC-38)']")
	private WebElement insuranceAdvisor;

	@FindBy(xpath = "//input[@id='loginUsername' or @id='login-email']")
	private WebElement usernameTextbox;

	@FindBy(xpath = "//input[@id='loginPassword' or @id='login-pass']")
	private WebElement passwordTextbox;

	@FindBy(id = "saveRoleLogin")
	private WebElement rememberCredentials;

	@FindBy(xpath = "//button[text()='Sign In']")
	private WebElement signinButton;

	public LoginPage(WebDriver driver)
	{
		super(driver);
	}

	public void clickOnInsuranceAdvisor()
	{
		safeClick(insuranceAdvisor);
	}

	public void loginInsuranceAdvisor()
	{
		wait.until(ExpectedConditions.visibilityOf(usernameTextbox));
		if (usernameTextbox.getAttribute("value").trim().isEmpty())
		{
			usernameTextbox.sendKeys("advisor@lifeshieldindia.in");
		}

		wait.until(ExpectedConditions.visibilityOf(passwordTextbox));
		if (passwordTextbox.getAttribute("value").trim().isEmpty())
		{
			passwordTextbox.sendKeys("Advisor@123");
		}

		List<WebElement> rememberList = driver.findElements(By.id("saveRoleLogin"));
		if (!rememberList.isEmpty() && rememberList.get(0).isDisplayed() && !rememberList.get(0).isSelected())
		{
			safeClick(rememberCredentials);
		}

		safeClick(signinButton);
	}
}