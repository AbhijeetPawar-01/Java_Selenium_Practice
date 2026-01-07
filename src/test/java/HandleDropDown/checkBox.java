package HandleDropDown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class checkBox {
	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

//		driver.findElement(By.xpath("//input[@id='checkBoxOption1']")).click();
//		Assert.assertTrue(driver.findElement(By.xpath("//input[@id='checkBoxOption1']")).isSelected());
//
//		driver.findElement(By.xpath("//input[@id='checkBoxOption1']")).click();
//		Assert.assertFalse(driver.findElement(By.xpath("//input[@id='checkBoxOption1']")).isSelected());
//
//		driver.quit();

		System.out.println(driver.findElements(By.xpath("//input[@type='checkbox']")).size());

		driver.quit();
	}

}
