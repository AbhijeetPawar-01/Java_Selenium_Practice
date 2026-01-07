package HandleDropDown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropDown3 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		driver.findElement(By.id("autosuggest")).sendKeys("IND");
		List<WebElement> list = driver.findElements(By.xpath("//li[@class='ui-menu-item']"));

		for (WebElement op : list) {

			String countryName = op.getText();
			if (countryName.equalsIgnoreCase("India")) {

				op.click();

			}

		}
		driver.quit();
	}
}
