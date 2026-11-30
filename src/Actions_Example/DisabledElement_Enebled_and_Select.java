package Actions_Example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DisabledElement_Enebled_and_Select {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver = new ChromeDriver();
		
		driver.navigate().to("https://proposalfinder.com/create-wedding-profile");
		Thread.sleep(1000);
		
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		//clicking on edit button from basic details
		driver.findElement(By.xpath("//input[@class='basic-edit edit section-btn']")).click();
		Thread.sleep(1000);
		
		WebElement gender_ele = driver.findElement(By.id("cp-gender"));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		//removing disabled attribute
		js.executeScript("arguments[0].removeAttribute(\"disabled\")", gender_ele);
		Thread.sleep(1000);
		
		Select select = new Select(gender_ele);
		
		select.selectByVisibleText("Female");
		Thread.sleep(1000);
		
		
		
		driver.close();

	}

}
