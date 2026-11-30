package Actions_Example;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Page_Scroll_With_JavaScript {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.amazon.in/");
		Thread.sleep(1000);
		
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		//page down
		js.executeScript("window.scrollBy(0,300)");
		Thread.sleep(1000);
		
		//page up
		js.executeScript("window.scrollBy(0,-300)");
		Thread.sleep(1000);
		
		//page start - home
		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		Thread.sleep(1000);
		
		//page end - end
		js.executeScript("window.scrollTo(document.body.scrollHeight,0)");
		Thread.sleep(1000);
		
		driver.close();
		
				
		driver.close();
		
		
	}

}
