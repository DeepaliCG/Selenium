package Actions_Example;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Upper_Case_Coversion_Logic {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.letskodeit.com/practice");
		Thread.sleep(1000);
		
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		WebElement auto_sug_ele = driver.findElement(By.xpath("//input[@id='autosuggest']"));
		
		Actions action = new Actions(driver);
		
		auto_sug_ele.click();
		Thread.sleep(1000);
		
		// press shift key + type + releaase shift key
		action.keyDown(auto_sug_ele,Keys.SHIFT).sendKeys("deepali").keyUp(Keys.SHIFT).perform();
		Thread.sleep(1000);
		
		driver.close();

	}

}
