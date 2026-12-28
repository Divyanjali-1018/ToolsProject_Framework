package POMPackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver=null;
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);	
	}
	@FindBy(xpath="//div[@class='checkbox']//label[contains(.,' Hammer ')]")
	private WebElement checkboxHammer;
	
	@FindBy(xpath="//select[@class='form-select']")
	private WebElement priceDropdown;
	
	@FindBy(xpath="//div[@data-test='sorting_completed']//a[@class='card'][1]//div[@class='card-body']//h5")
	private WebElement nameOfFirstProd;
	
	@FindBy(xpath="//div[@data-test='sorting_completed']//a[@class='card'][1]//div[@class='card-footer']//span[@data-test='product-price']")
	private WebElement priceOfFirstProd;
	
	@FindBy(xpath="//div[@data-test='sorting_completed']//a[@class='card'][1]")
	private WebElement FirstProd;
	
//	@FindBy(xpath="//button[@class='bug-hunting-btn']")
//	private WebElement bugHuntingBtn;
//	
//	public WebElement getbugHuntingBtn() {
//		return bugHuntingBtn;
//	}
//	
//	public void clickBugHuntingButton() {
//		bugHuntingBtn.click();
//	}
//	
	public WebElement getCheckboxHammer() {
		return checkboxHammer;
	}

	public WebElement getPriceDropdown() {
		return priceDropdown;
	}

	public WebElement getNameOfFirstProd() {
		return nameOfFirstProd;
	}

	public WebElement getPriceOfFirstProd() {
		return priceOfFirstProd;
	}

	public void ClickFirstProd() {
		FirstProd.click();
	}
}
