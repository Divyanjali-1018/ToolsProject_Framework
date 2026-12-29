package practiceTests;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Top5BooksTest {

	WebDriver driver;
	Workbook wb;
	Sheet sh;

	@BeforeClass
	public void setUp() throws IOException {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		FileInputStream fis=new FileInputStream("Top5BooksSheet.xlsx");
		wb = WorkbookFactory.create(fis);
		fis.close();

		sh = wb.getSheet("books");
		Row row1=sh.getRow(0);
		row1.getCell(0).setCellValue("Category");
		row1.getCell(1).setCellValue("Book Title");
		row1.getCell(2).setCellValue("Ratings");
		row1.createCell(3).setCellValue("Price");
	}

	@BeforeMethod
	public void openHomePage() {
		driver.get("https://books.toscrape.com/index.html");
	}

	@Test(priority = 1)
	public void travelBooks() {
		driver.findElement(By.xpath("//div[@class='side_categories']//ul[not(@class='nav nav-list')]//a[normalize-space(text())='Travel']")).click();

		List <WebElement> titles=driver.findElements(By.xpath("//ol[@class='row']//article//h3//a"));
		for(int i=0;i<5;i++) {
			WebElement title=titles.get(i);
			Row r2=sh.createRow(i+1);
			r2.createCell(0).setCellValue("Travel");
			r2.createCell(1).setCellValue(title.getDomAttribute("title"));
		}

		List <WebElement> ratings=driver.findElements(By.xpath("//ol[@class='row']//div[@class='image_container']/following-sibling::p"));
		for(int i=0;i<5;i++) {
			WebElement rating=ratings.get(i);
			Row r2=sh.getRow(i+1);
			r2.createCell(2).setCellValue(rating.getDomAttribute("class").replace("star-rating ", ""));
		}

		List <WebElement> prices=driver.findElements(By.xpath("//ol[@class='row']//p[@class='price_color']"));
		for(int i=0;i<5;i++) {
			sh.getRow(i+1).createCell(3).setCellValue(prices.get(i).getText());
		}
	}

	@Test(priority = 2)
	public void mysteryBooks() {
		driver.findElement(By.xpath("//div[@class='side_categories']//ul[not(@class='nav nav-list')]//a[normalize-space(text())='Mystery']")).click();

		List <WebElement> titles=driver.findElements(By.xpath("//ol[@class='row']//article//h3//a"));
		for(int i=0;i<5;i++) {
			WebElement title=titles.get(i);
			Row r6=sh.createRow(i+6);
			r6.createCell(0).setCellValue("Mystery");
			r6.createCell(1).setCellValue(title.getDomAttribute("title"));
		}

		List <WebElement> ratings=driver.findElements(By.xpath("//ol[@class='row']//div[@class='image_container']/following-sibling::p"));
		for(int i=0;i<5;i++) {
			WebElement rating=ratings.get(i);
			Row r6=sh.getRow(i+6);
			r6.createCell(2).setCellValue(rating.getDomAttribute("class").replace("star-rating ", ""));
		}

		List <WebElement> prices=driver.findElements(By.xpath("//ol[@class='row']//p[@class='price_color']"));
		for(int i=0;i<5;i++) {
			sh.getRow(i+6).createCell(3).setCellValue(prices.get(i).getText());
		}
	}

	@AfterClass(alwaysRun = true)
	public void tearDown() throws IOException {
		if (wb != null) {
			FileOutputStream fos=new FileOutputStream("Top5BooksSheet.xlsx");
			wb.write(fos);
			fos.close();
			wb.close();
		}
		driver.quit();
	}
}