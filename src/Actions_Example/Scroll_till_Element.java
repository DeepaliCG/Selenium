package Actions_Example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scroll_till_Element {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver = new ChromeDriver();
		
		driver.navigate().to("https://vinothqaacademy.com/mouse-event/");
		Thread.sleep(1000);
		
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		//scroll till we get reset button placed below drag drop option
		WebElement reset_btn_ele = driver.findElement(By.id("resetBtn"));
		Thread.sleep(1000);
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView()", reset_btn_ele);
		Thread.sleep(5000);
		
		driver.close();
		
		

	}

}
