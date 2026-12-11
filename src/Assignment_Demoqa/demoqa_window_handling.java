package Assignment_Demoqa;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class demoqa_window_handling {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://demoqa.com/");
		Thread.sleep(1000);
		
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,200)");
		Thread.sleep(1000);
		
		driver.findElement(By.linkText("Elements")).click();
//		Thread.sleep(1000);
		
//		driver.navigate().refresh();
//		Thread.sleep(1000);
		
		driver.findElement(By.className("text")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.id("userName")).sendKeys("Deepali");
		Thread.sleep(1000);
		
		driver.findElement(By.id("userEmail")).sendKeys("deepali@gmail.com");
		Thread.sleep(1000);
		
		driver.findElement(By.id("currentAddress")).sendKeys("Navi Mumbai");
		Thread.sleep(1000);
		
		js.executeScript("window.scrollBy(0,200)");
		Thread.sleep(1000);
		
		driver.findElement(By.id("permanentAddress")).sendKeys("Navi Mumbai");
		Thread.sleep(1000);
		
		driver.findElement(By.id("submit")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.linkText("Buttons")).click();
		Thread.sleep(1000);
		
		WebElement double_click_ele = driver.findElement(By.id("doubleClickBtn"));
		Actions actions = new Actions(driver);
		actions.doubleClick(double_click_ele).perform();
		Thread.sleep(1000);
		
		WebElement right_click_ele = driver.findElement(By.id("rightClickBtn"));
		Actions actions_right_click = new Actions(driver);
		actions_right_click.contextClick(right_click_ele).perform();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//button[text()='Click Me']")).click();
		Thread.sleep(1000);

		driver.navigate().refresh();
		Thread.sleep(1000);
		
		js.executeScript("window.scrollBy(0,400)");
		Thread.sleep(5000);
			
		
		WebElement link_ele = driver.findElement(By.xpath("//span[text()='Links']"));
		System.out.println("Text on hyperlink : "+link_ele.getText());
//		Actions actions_link = new Actions(driver);
//		actions_link.click(link_ele).perform();
		Thread.sleep(5000);
		link_ele.click();
		System.out.println("after click on links");
		Thread.sleep(1000);
		
		Actions actions_page_up = new Actions(driver);
		actions_page_up.keyDown(Keys.PAGE_UP).perform();
		actions_page_up.keyDown(Keys.PAGE_UP).perform();
		Thread.sleep(1000);
		
		driver.findElement(By.linkText("Home")).click();
		Thread.sleep(1000);
		
		Set <String> child_window = driver.getWindowHandles();
		List <String> handle = new ArrayList<String>();
		handle.addAll(child_window);
		Thread.sleep(1000);
		
		driver.switchTo().window(handle.get(0));
		Thread.sleep(1000);
		
		driver.findElement(By.id("created")).click();
		Thread.sleep(5000);
		
		js.executeScript("window.scrollBy(0,600)");
		Thread.sleep(5000);
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//div[text()='Alerts, Frame & Windows']")).click();
		Thread.sleep(1000);
		
		js.executeScript("window.scrollBy(0,-400)");
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//span[text()='Alerts']")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.id("alertButton")).click();
		Thread.sleep(1000);
		
		Alert alert = driver.switchTo().alert();
		alert.accept();
		Thread.sleep(1000);
		
		driver.findElement(By.id("timerAlertButton")).click();
		Thread.sleep(5000);
		Thread.sleep(5000);
		alert.accept();
		Thread.sleep(2000);
		
		
		driver.findElement(By.id("confirmButton")).click();
		Thread.sleep(1000);
		alert.dismiss();
		Thread.sleep(1000);
		
		driver.findElement(By.id("promtButton")).click();
		Thread.sleep(5000);
		System.out.println("text on alert: "+alert.getText());
		driver.switchTo().alert();
		driver.switchTo().alert().sendKeys("Deepali");
//		alert.sendKeys("Deepali");
		Thread.sleep(5000);
		alert.accept();
		Thread.sleep(5000);
		
		
		
		
		driver.quit();
		
		
		
		
		
		
	}

}
