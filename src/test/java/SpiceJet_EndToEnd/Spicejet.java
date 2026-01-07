package SpiceJet_EndToEnd;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Spicejet {
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.get("https://rahulshettyacademy.com/dropdownsPractise/#");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// System.out.println(driver.findElement(By.id("Div1")).getDomAttribute("style"));
		driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_0")).click();
		System.out.println(driver.findElement(By.id("Div1")).getDomAttribute("style"));

		if (driver.findElement(By.id("Div1")).getDomAttribute("style").contains("0.5")) {
			System.out.println("is disabled");
		}

		else {

			System.out.println("Enabled");
		}

		driver.findElement(By.xpath("//span[@id='ctl00_mainContent_ddl_originStation1_CTXTaction']")).click();

		driver.findElement(By.xpath("//a[@value='BLR']")).click();
		driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='MAA']"))
				.click();
		Thread.sleep(2000);

		driver.findElement(By.className("ui-datepicker-current-day")).click();

		driver.findElement(By.id("divpaxinfo")).click();

		System.out.println("before selecting" + driver.findElement(By.id("divpaxinfo")).getText());

		for (int i = 1; i < 3; i++) {
			driver.findElement(By.id("hrefIncAdt")).click();

			System.out.println("After" + driver.findElement(By.id("divpaxinfo")).getText());

		}
		WebElement DropDown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));

		Select select = new Select(DropDown);
		select.selectByIndex(1);

		driver.findElement(By.name("ctl00$mainContent$btn_FindFlights")).click();
		driver.quit();
	}

}
