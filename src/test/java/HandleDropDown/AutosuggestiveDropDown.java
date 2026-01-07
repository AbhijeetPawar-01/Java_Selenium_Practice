package HandleDropDown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutosuggestiveDropDown {
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		driver.findElement(By.id("autosuggest")).sendKeys("Ind");

		Thread.sleep(2000);

		List<WebElement> options = driver.findElements(By.cssSelector("li[class=ui-menu-item] a"));
		// int size = options.size();
		System.out.println(options.size());

		for (int i = 0; i < options.size(); i++) {

			System.out.println(options.get(i).getText());

			if (options.get(i).getText().equalsIgnoreCase("India")) {
				options.get(i).click();
				break;
			}

		}

//		for (WebElement option : options) {
//			if (option.getText().equalsIgnoreCase("India")) {
//
//				option.click();
//				break;
//
//			}
//
//		}
		// driver.quit();

	}
	// ul[@role='listbox']//li//div[@role='option']
}
