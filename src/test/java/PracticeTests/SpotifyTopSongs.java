package PracticeTests;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.time.Duration;
import java.util.List;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SpotifyTopSongs {

	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		FileInputStream fis = new FileInputStream("SpotifyTopSongs.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
//		Sheet sh = wb.getSheet("songs");
		Sheet sh = wb.getSheet("songs");
		if (sh == null) {
			sh = wb.createSheet("songs");
		}
		fis.close();

		String[] artists = { "Arijit Singh", "Taylor Swift" };
		int row = 0;

		for (String artist : artists) {
			driver.get("https://open.spotify.com/search/" + artist.replace(" ", "%20") + "/artists");
			driver.findElement(By.cssSelector("main a[href^='/artist/']")).click();
			Thread.sleep(5000);

			List<WebElement> songs = driver.findElements(
					By.cssSelector("main a[data-testid='internal-track-link']"));

			for (int i = 0; i < 5; i++) {
				sh.createRow(row).createCell(0).setCellValue(artist);
				sh.getRow(row).createCell(1).setCellValue(songs.get(i).getText());
				row++;
			}
		}

		FileOutputStream fos = new FileOutputStream("SpotifyTopSongs.xlsx");
		wb.write(fos);
		wb.close();
		fos.close();
		driver.quit();
	}
}