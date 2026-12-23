package POMPackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
	WebDriver driver=null;
	public ProductPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//button[@id='btn-increase-quantity']")
	private WebElement increaseQuantityBtn;
	
	@FindBy(xpath="//button[@id='btn-add-to-cart']")
	private WebElement addToCartBtn;
	
	@FindBy(xpath="//a[@data-test='nav-cart']")
	private WebElement cartBtn;
	
	public WebElement getIncreaseQuantityBtn() {
		return increaseQuantityBtn;
	}

	public WebElement getAddToCartBtn() {
		return addToCartBtn;
	}

	public WebElement getCartBtn() {
		return cartBtn;
	}
	public void ClickOnIncreaseQuantityBtn() {
		increaseQuantityBtn.click();
	}
	public void ClickOnAddToCartBtn() {
		addToCartBtn.click();
	}
	public void ClickOnCartBtn() {
		cartBtn.click();
	}
}
