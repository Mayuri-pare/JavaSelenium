package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

	public class PimPom {

		@FindBy(xpath = "//button[text()=' Add ']")
		private WebElement addPlus;
		
		@FindBy(name = "firstName")
		private WebElement firstName;
		
		@FindBy(name = "middleName")
		private WebElement middleName;
	
		@FindBy(name = "lastName")
		private WebElement lastName;
		
		@FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
		private WebElement empid;
		
		@FindBy(xpath = "//button[@type='submit']")
		private WebElement save;
		
		@FindBy(xpath = "//span[@class='oxd-switch-input oxd-switch-input--active --label-right']")
		private WebElement toggleButton;
		
		@FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[3]")
		private WebElement username;
		
		@FindBy(xpath = "//span[@class='oxd-radio-input oxd-radio-input--active --label-right oxd-radio-input']")
		private WebElement selectButton;
		
		@FindBy(xpath = "//input[@type='password']")
		private WebElement password;
		
		@FindBy(xpath = "(//input[@type='password'])[2]")
		private WebElement confirmPassword;
		
		public PimPom(WebDriver driver) {
			PageFactory.initElements(driver, this);
		}
		
		public WebElement addPlus() {
			return addPlus;
		}
		
		public WebElement firstName() {
			return firstName;
		}
		
		public WebElement middleName() {
			return middleName;
		}
		
		public WebElement lastName() {
			return lastName;
		}
		
		public WebElement empid() {
			return empid;
		}
		
		public WebElement toggleButton() {
			return toggleButton;
		}
		
		public WebElement save() {
			return save;
		}
	
		public WebElement username() {
			return username;
		}
		
		public WebElement selectButton() {
			return selectButton;
		}
		
		public WebElement password() {
			return password;
		}
		
		public WebElement confirmPassword() {
			return confirmPassword;
		}
	
	
}
