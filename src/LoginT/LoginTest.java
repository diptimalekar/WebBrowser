package LoginT;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.SourceType;

public class LoginTest {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
		
		
		WebElement Logo = driver.findElement(By.xpath("//*[@id=\"login\"]/h2"));
		boolean isLogodisplayed = Logo.isDisplayed();
		System.out.println(isLogodisplayed);		
		//Username 
		  WebElement Username = driver.findElement(By.xpath("//*[@id=\"username\"]"));
		 Username.sendKeys("student");//compilation error because sendKeys() returns nothing.
		 System.out.println(Username.getAttribute("value"));// getting value 
		
		
		//Pass
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("Password123");
		
		// Submit button 
		driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
		
	}

}
