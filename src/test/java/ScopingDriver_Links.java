import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScopingDriver_Links {
	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		System.out.println(driver.findElements(By.tagName("a")).size());

		WebElement footer = driver.findElement(By.id("gf-BIG"));

		System.out.println(footer.findElements(By.tagName("a")).size());

		WebElement firstColumn = footer.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));

		System.out.println(firstColumn.findElements(By.tagName("a")).size());
		driver.quit();

	}

}
