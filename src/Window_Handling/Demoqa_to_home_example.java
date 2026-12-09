package Window_Handling;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demoqa_to_home_example {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/links");
		Thread.sleep(1000);
		
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		driver.findElement(By.linkText("Home")).click();
		Thread.sleep(1000);
		
		Set<String> child_window = driver.getWindowHandles();
		Iterator <String> child_iterator = child_window.iterator();
		
		String parent = child_iterator.next();
		String child = child_iterator.next();
		
		driver.switchTo().window(child);
		Thread.sleep(1000);
		
		driver.findElement(By.className("banner-image")).click();
		
		Thread.sleep(1000);
		
		driver.switchTo().window(child);
		Thread.sleep(1000);
		
		driver.switchTo().window(parent);
		Thread.sleep(1000);
		
		driver.findElement(By.id("created")).click();
		Thread.sleep(1000);
		
		
		

	}

}
