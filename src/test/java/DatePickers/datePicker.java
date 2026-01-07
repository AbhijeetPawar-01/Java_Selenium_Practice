package DatePickers;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class datePicker {
//
//	static String month = "November";
//	static String year = "2025";
//	static String date = "23";

	public static void main(String[] args) {

		String month = "November";
		String year = "2025";
		String date = "23";

		WebDriver driver = new ChromeDriver();

		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		driver.switchTo().frame(0);

		driver.findElement(By.id("datepicker")).click();

		while (true) {

			String currentMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String currentYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();

			if (currentMonth.equals(month) && currentYear.equals(year)) {

				break;

			}

			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();

		}

		List<WebElement> allDates = driver
				.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//a"));

		for (WebElement date1 : allDates) {

			if (date1.getText().equals(date)) {

				date1.click();
				break;
			}

		}

	}

}
