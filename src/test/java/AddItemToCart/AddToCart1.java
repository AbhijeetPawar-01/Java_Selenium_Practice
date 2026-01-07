package AddItemToCart;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddToCart1 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		String[] itemsNeeded = { "Cucumber", "Brocolli", "Beetroot" };

		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		driver.manage().window().maximize();

		List<WebElement> ProductNames = driver.findElements(By.cssSelector("h4.product-name"));

		for (int i = 0; i < ProductNames.size(); i++) {

			String[] names = ProductNames.get(i).getText().split("-"); // 30
			String formatitem = names[0].trim();
			List items = Arrays.asList(itemsNeeded);

			if (items.contains(formatitem)) {

				driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
			}

		}

		driver.quit();
	}

}
