package Date_Picker;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DatePicker_Globalsqa {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver = new ChromeDriver();
		
		driver.navigate().to("https://www.globalsqa.com/demo-site/datepicker/#DropDown%20DatePicker");
		Thread.sleep(5000);
		
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,100)");
		Thread.sleep(5000);
		
		driver.findElement(By.id("DropDown DatePicker")).click();
		Thread.sleep(5000);
		
		//selecting 1st frame to click on datepicker
		WebElement frame_ele = driver.findElement(By.xpath("//iframe[@class=\"demo-frame\"][1]"));		
		driver.switchTo().frame(frame_ele);
		Thread.sleep(5000);
		Thread.sleep(5000);
		
		//not getting clicked????
		driver.findElement(By.id("datepicker")).click();
		Thread.sleep(1000);
		
		//selecting year
		WebElement year_ele = driver.findElement(By.xpath("//select[@class=\"ui-datepicker-year\"]"));
		
		Select select_yr = new Select(year_ele);
		select_yr.selectByValue("2025");
		Thread.sleep(1000);
		
		//selecting month
		WebElement month_ele = driver.findElement(By.xpath("class=\"ui-datepicker-month\""));
		Select select_mnth = new Select(month_ele);
		select_mnth.selectByValue("0");
		Thread.sleep(1000);
		
		//clicking on date
		driver.findElement(By.linkText("3")).click();
		Thread.sleep(1000);
		
		driver.close();
		
		
	}

}
