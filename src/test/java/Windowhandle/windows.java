package Windowhandle;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class windows {
	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.manage().window().maximize();

		driver.findElement(By.cssSelector("a.blinkingText")).click();
		Set<String> windows = driver.getWindowHandles();
		Iterator<String> a = windows.iterator();
		String ParentID = a.next();
		String cildID = a.next();

		driver.switchTo().window(cildID);

		String email = driver.findElement(By.cssSelector("p.im-para.red")).getText();
		String emailID = email.split("at")[1].trim().split(" ")[0];
		
		System.out.println(emailID);
		driver.switchTo().window(ParentID);
		driver.findElement(By.id("username")).sendKeys(emailID);
	}
}
