package Rough_Work_Folder;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Test {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demoqa.com");
		Thread.sleep(1000);
		
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,200)");
		Thread.sleep(1000);
		
		driver.findElement(By.linkText("Elements")).click();
		Thread.sleep(1000);
		
		driver.navigate().refresh();
		
		//----- Widgets -----
				WebElement widgets_ele = driver.findElement(By.xpath("//div[text()='Widgets']"));
				js.executeScript("arguments[0].scrollIntoView()", widgets_ele);
				Thread.sleep(1000);
				
				widgets_ele.click();
				Thread.sleep(1000);
				
				
		
		//----- slider -----
				WebElement slider_ele = driver.findElement(By.xpath("//a[@href=\"/slider\"]"));
				js.executeScript("arguments[0].scrollIntoView()",slider_ele);
				Thread.sleep(1000);
				
				slider_ele.click();
				Thread.sleep(1000);
				
				Actions actions_scroll_up = new Actions(driver);
				actions_scroll_up.keyDown(Keys.PAGE_UP).perform();
				actions_scroll_up.keyDown(Keys.PAGE_UP).perform();
				
				
				Thread.sleep(1000);
				
				WebElement slider_obj_ele = driver.findElement(By.xpath("//input[@class=\"range-slider range-slider--primary\"]"));
				
				Actions actions_slider = new Actions(driver);
				actions_slider.dragAndDropBy(slider_obj_ele, 0, 200).perform();
				Thread.sleep(1000);
				
				Actions action_pg_dwn = new Actions(driver);
				action_pg_dwn.keyDown(Keys.PAGE_DOWN).perform();
				action_pg_dwn.keyDown(Keys.PAGE_DOWN).perform();
				Thread.sleep(1000);
				
				WebElement tool_tip_option = driver.findElement(By.xpath("//span[text()='Tool Tips']"));
//				js.executeScript("arguments[0].scrollIntoView()",tool_tip_option);
//				Thread.sleep(1000);
				
				tool_tip_option.click();
				Thread.sleep(1000);
				
				
		
		

	}

}
