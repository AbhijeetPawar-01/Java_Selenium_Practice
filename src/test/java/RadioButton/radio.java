package RadioButton;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class radio {
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/#");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		System.out.println(driver.findElement(By.id("Div1")).getDomAttribute("style"));
		
		driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();
		driver.findElement(By.id("Div1")).getDomAttribute("style").contains("1");
		if(driver.findElement(By.id("Div1")).getDomAttribute("style").contains("1")) {
			
			System.out.println("its enabled");
		}
		
		
		
		driver.quit();
		

	}

}
