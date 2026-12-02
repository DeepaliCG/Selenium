package Actions_Example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ToolTip_JQuery {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver = new ChromeDriver();
		
		driver.get("https://jqueryui.com/tooltip/");
		Thread.sleep(1000);
		
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		System.out.println("before linktext");
		WebElement frame = driver.findElement(By.xpath("//iframe[@class=\"demo-frame\"][1]"));
		driver.switchTo().frame(frame);
		Thread.sleep(1000);
		
		WebElement tooltip_ele = driver.findElement(By.linkText("ThemeRoller"));
		Thread.sleep(1000);
		
		System.out.println("after linktext");
		
		Actions action = new Actions(driver);
		
		action.moveToElement(tooltip_ele).perform();
		Thread.sleep(1000);
		
		//not getting title printed on console??????
		String tooltip_text = tooltip_ele.getAttribute("title");
		Thread.sleep(1000);
		System.out.println("Tooltip Text : "+tooltip_text);
		Thread.sleep(1000);
		
		String test_1 = "ThemeRoller: jQuery UI's theme builder application";
		System.out.println("Test_1 : "+test_1);
		
//		driver.close();
		

	}

}
