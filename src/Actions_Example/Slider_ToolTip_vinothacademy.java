package Actions_Example;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Slider_ToolTip_vinothacademy {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver = new ChromeDriver();
	
		driver.navigate().to("https://vinothqaacademy.com/mouse-event/");
		Thread.sleep(1000);
		
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		Actions action = new Actions(driver);
		Thread.sleep(1000);
		action.keyDown(Keys.PAGE_DOWN).perform();
		Thread.sleep(1000);
		action.keyDown(Keys.PAGE_DOWN).perform();
		Thread.sleep(1000);
		action.keyDown(Keys.PAGE_DOWN).perform();
		Thread.sleep(1000);
		
		
		WebElement tooltip_ele = driver.findElement(By.id("tooltipTarget"));
		Thread.sleep(1000);
		
		
		action.moveToElement(tooltip_ele).perform();
		
		
		String tooltip_text = tooltip_ele.getAttribute("title");
		System.out.println("Tooltip Text : "+tooltip_text);
		
		WebElement slider_ele = driver.findElement(By.id("handle_max"));
		Thread.sleep(1000);
		
		action.dragAndDropBy(slider_ele, 0, 100).perform();
		Thread.sleep(1000);
		
		System.out.println("Slider action completed");
		
		action.keyDown(Keys.PAGE_DOWN).perform();
		Thread.sleep(1000);
		

	}

}
