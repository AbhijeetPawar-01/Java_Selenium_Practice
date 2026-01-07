package HandleDropDown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class autosuggestionPractice {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		driver.findElement(By.name("q")).sendKeys("selenium");

		List<WebElement> list = driver.findElements(By.xpath("//ul[@role='listbox']//li//div[@role='option']"));

		System.out.println(list.size());

//		for (int i = 0; i < list.size(); i++) {
//			String names = list.get(i).getText();
//			if (list.get(i).getText().equals("selenium")) {
//
//				list.get(i).click();
//				break;
//			}
//
//		}

		for (WebElement li : list) {

			if (li.getText().equalsIgnoreCase("selenium")) {

				li.click();
				break;
			}

		}

	}
}
