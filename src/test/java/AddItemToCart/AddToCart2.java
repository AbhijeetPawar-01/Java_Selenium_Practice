package AddItemToCart;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddToCart2 {
	public static void main(String[] args) {
		String[] itemNeeded = { "Cucumber", "Brocolli", "Beetroot" };
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/");

		driver.manage().window().maximize();

		List<WebElement> allItems = driver.findElements(By.cssSelector("h4.product-name"));

		for (int i = 0; i < allItems.size(); i++) {

			String[] names = allItems.get(i).getText().split("-");
			String formated_names = names[0].trim();
			List items = Arrays.asList(itemNeeded);

			if (items.contains(formated_names)) {

				driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
			}

		}
		driver.quit();

	}
}
