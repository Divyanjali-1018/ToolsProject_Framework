package POMPackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	WebDriver driver;
	public CartPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//table[@class='table table-hover']//tbody//tr//td[1]//span")
	private WebElement prodNameInCart;
	
	@FindBy(xpath="//table[@class='table table-hover']//tbody//tr//td[3]//span")
	private WebElement prodPriceInCart;
	
	@FindBy(xpath="//table[@class='table table-hover']//tbody//tr//td[4]//span")
	private WebElement totalPriceInCart;
	
	public WebElement getProdNameInCart() {
		return prodNameInCart;
	}

	public WebElement getProdPriceInCart() {
		return prodPriceInCart;
	}

	public WebElement getTotalPriceInCart() {
		return totalPriceInCart;
	}

	public String getProductName() {
		return prodNameInCart.getText();
	}
	public String getProductPrice() {
		return prodPriceInCart.getText();
	}
	public String getTotalPrice() {
		return totalPriceInCart.getText();
	}
}
