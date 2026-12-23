package PracticeTests;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import POMPackage.CartPage;
import POMPackage.HomePage;
import POMPackage.ProductPage;
import WebDriverUtility.WebDriverUtility;

public class FindingHammerTest {
	WebDriver driver;
	
	@Test
	public void findExpensiveHammer() {
		String browser=System.getProperty("browser");
		WebDriverUtility wu=new WebDriverUtility();
		driver=wu.launchBrowser(browser);
		driver.get("https://practicesoftwaretesting.com/");
		wu.maximizeScreen(driver);
		wu.implicitlyWait(driver);
		
		HomePage hp=new HomePage(driver);
		hp.getCheckboxHammer().click();
		
		WebElement price=hp.getPriceDropdown();
		Select sel=new Select(price);
		sel.selectByValue("price,desc");
		
		String ProdName=hp.getNameOfFirstProd().getText();
		String ProdPrice=hp.getPriceOfFirstProd().getText();
		
		hp.ClickFirstProd();
		ProductPage pp=new ProductPage(driver);
		pp.ClickOnIncreaseQuantityBtn();
		pp.ClickOnAddToCartBtn();
		
		wu.explicitlyWaitForInvisibilityOfElement(driver, driver.findElement(By.xpath("//div[@class='ng-tns-c969959638-0 toast-message ng-star-inserted']")));
		wu.explicitlyWaitForClickabilityOfElement(driver, pp.getCartBtn());
		pp.ClickOnCartBtn();
		CartPage cp=new CartPage(driver);
		String actName=cp.getProductName();
		String actPrice=cp.getProductPrice();
		String TotalPrice=cp.getTotalPrice();
		
		if(ProdName.equals(actName.stripTrailing())) {
			System.out.println("Names matching");
		}
		else {
			System.out.println("Names not matching");
		}
		if(ProdPrice.equals(actPrice)) {
			System.out.println("Prices matching");
		}
		else {
			System.out.println("Prices not matching");
		}
		float priceInt=Float.parseFloat(ProdPrice.replace("$","").trim());
		float totalPriceInt=Float.parseFloat(TotalPrice.replace("$", "").trim());
		if(priceInt*2==totalPriceInt) {
			System.out.println("the total equals price × 2");
		}
		System.out.println("Product price = "+ProdPrice);
		System.out.println("Total price = "+TotalPrice);
		
		driver.quit();
	}

}
