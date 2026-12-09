package Window_Handling;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class demoqa_arraylist_register_home {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demoqa.com/");
		Thread.sleep(1000);
		
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//img[@alt=\"Selenium Online Training\"]")).click();
		Thread.sleep(1000);
		
//		driver.switchTo().newWindow(WindowType.TAB);
//		Thread.sleep(1000);
		
		
//		driver.switchTo().newWindow(WindowType.TAB);
//		Thread.sleep(1000);
//		driver.get("https://www.toolsqa.com/selenium-training/#enroll-form");
//		Thread.sleep(1000);
		
		Set <String> child_window = driver.getWindowHandles();
		List<String> handle = new ArrayList<String>();
		handle.addAll(child_window);
		Thread.sleep(5000);
		
		
		driver.switchTo().window(handle.get(1));
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//a[@class=\"btn btn-primary-shadow btn-block\"]")).click();
		Thread.sleep(1000);		
		
		driver.switchTo().window(handle.get(0));
		Thread.sleep(1000);
		
		driver.quit();
		
		

	}

}
