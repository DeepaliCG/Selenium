package Actions_Example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Slider_JQuery {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver = new ChromeDriver();
		
		driver.get("https://jqueryui.com/slider/");
		Thread.sleep(1000);
		
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		WebElement frame = driver.findElement(By.xpath("//iframe[@class=\"demo-frame\"][1]"));
		
		driver.switchTo().frame(frame);
		Thread.sleep(1000);
		
		WebElement slider_ele = driver.findElement(By.xpath("//span[@class=\"ui-slider-handle ui-corner-all ui-state-default\"]"));
		Thread.sleep(1000);
		
		Actions action = new Actions(driver);
		
		action.dragAndDropBy(slider_ele, 0, 100).perform();
		Thread.sleep(1000);
		
		int slider_width = slider_ele.getSize().getWidth();
		System.out.println("width : "+slider_width );
		Thread.sleep(1000);
		
		int slider_h = slider_ele.getSize().getHeight();
		System.out.println("Height : "+slider_h );
		Thread.sleep(1000);
		

	}

}
