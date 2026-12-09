package Window_Handling;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class demoqa_new_tab_new_window_iterator {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver = new ChromeDriver();
		
		driver.navigate().to("https://demoqa.com/browser-windows");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		driver.findElement(By.id("tabButton")).click();
		Thread.sleep(1000);
		
		Set<String> child_window = driver.getWindowHandles();
		Iterator <String> child_iterator = child_window.iterator();
		
		String parent = child_iterator.next();
		String child = child_iterator.next();
		Thread.sleep(1000);
		
		driver.switchTo().window(child);
		Thread.sleep(1000);
		
		WebElement new_tab = driver.findElement(By.id("sampleHeading"));
		
		System.out.println("Text on Screen :"+new_tab.getText()+":");
		Thread.sleep(1000);
		
		driver.switchTo().window(parent);
		Thread.sleep(1000);
		
		driver.findElement(By.id("windowButton")).click();
		Thread.sleep(1000);
		
		driver.switchTo().window(child);
		Thread.sleep(1000);
		
		WebElement new_window = driver.findElement(By.id("sampleHeading"));
		
		System.out.println("Text on New Window : "+new_window.getText());
		Thread.sleep(1000);
		
		driver.quit();
		
		
		

	}

}
