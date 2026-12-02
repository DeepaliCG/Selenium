package Actions_Example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FrameSwitch_DragDrop_JQuery {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver = new ChromeDriver();
		
		driver.get("https://jqueryui.com/droppable/");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		WebElement frame_ele = driver.findElement(By.xpath("//iframe[@class=\"demo-frame\"][1]"));
		driver.switchTo().frame(frame_ele);
		Thread.sleep(1000);
		
		WebElement source_ele = driver.findElement(By.id("draggable"));
		Thread.sleep(1000);
				
		WebElement dest_ele = driver.findElement(By.id("droppable"));
		Thread.sleep(1000);
		
		Actions action = new Actions(driver);
		
		action.dragAndDrop(source_ele, dest_ele).perform();
		Thread.sleep(1000);
		
		driver.close();
		

	}

}
