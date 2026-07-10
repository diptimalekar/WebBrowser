package LoginT;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		
		/* Click On OKAY Button 
		 driver.findElement(By.xpath(".//*[@id=\"content\"]/div/ul/li[1]/button")).click();
		 Alert OkB = driver.switchTo().alert();
		 System.out.println(OkB.getText());
		 OkB.accept();   */
		 
		 
		
		/*
		//Click On OKAY or Dismiss Button 
		//1) here we first write Return Type is Alert .
		//2)here is 2Type a)Accept();     b)Dismiss();
		 driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[2]/button")).click();
		 Alert OCB = driver.switchTo().alert();
		 System.out.println(OCB.getText());
		// OCB.accept();
		 OCB.dismiss();
		 */
		
		
		driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[3]/button")).click();
		Alert Text = driver.switchTo().alert();
		Text.sendKeys("Hello");
		//Thread.sleep(5000);
		System.out.println(Text.getText());
		Text.accept();
	}

}
