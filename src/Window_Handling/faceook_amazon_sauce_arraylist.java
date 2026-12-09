package Window_Handling;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class faceook_amazon_sauce_arraylist {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver = new ChromeDriver();
		//index 0
		driver.get("https://www.facebook.com/");
		Thread.sleep(1000);
		
		driver.switchTo().newWindow(WindowType.TAB);
		Thread.sleep(1000);
		//index 1
		driver.get("https://www.amazon.in/");
		Thread.sleep(1000);
		
		driver.switchTo().newWindow(WindowType.WINDOW);
		Thread.sleep(1000);
		//index 2
		driver.get("https://www.saucedemo.com/");
		Thread.sleep(1000);
		
		Set<String> childwindow = driver.getWindowHandles();
		List<String> handle = new ArrayList<String>();
		handle.addAll(childwindow);
		
		driver.findElement(By.id("user-name")).sendKeys("TEST");
		Thread.sleep(1000);
		
		driver.switchTo().window(handle.get(1));
		Thread.sleep(1000);
		
		String title = driver.getTitle();
		System.out.println("Title : "+title);
		
		driver.switchTo().window(handle.get(0));
		Thread.sleep(1000);
		
		driver.findElement(By.name("email")).sendKeys("Test");
		Thread.sleep(1000);
		
		driver.switchTo().window(handle.get(1));
		Thread.sleep(1000);
		
		driver.findElement(By.id("nav-orders")).click();
		Thread.sleep(1000);
		
		driver.quit();
		
		

	}

}
