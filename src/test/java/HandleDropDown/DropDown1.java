package HandleDropDown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropDown1 {
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.findElement(By.id("divpaxinfo")).click();
		Thread.sleep(2000);
		// driver.findElement(By.id("divpaxinfo")).click();
		for (int i = 1; i < 5; i++) {

			driver.findElement(By.id("hrefIncAdt")).click();
			System.out.println(driver.findElement(By.id("hrefIncAdt")).getText());

		}
		driver.quit();

	}
}
