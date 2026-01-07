package HandleDropDown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {
	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		WebElement dropDown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));

		Select select = new Select(dropDown);
		List<WebElement> options = select.getOptions();

		for (WebElement option : options) {
			System.out.println(option.getText());

		}
//		select.selectByIndex(1);
//		select.selectByVisibleText("AED");

		driver.close();
	}
}
