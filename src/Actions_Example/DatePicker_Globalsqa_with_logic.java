package Actions_Example;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePicker_Globalsqa_with_logic {
	
	//declaring input values
	static String input_year = "2026";
	static String input_month = "November";
	static String input_day = "10";

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		
		driver.navigate().to("https://www.globalsqa.com/demo-site/datepicker/");
		Thread.sleep(5000);
		
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,100)");
		Thread.sleep(1000);
		
		WebElement frame_ele = driver.findElement(By.xpath("//iframe[@class=\"demo-frame\"][1]"));
		driver.switchTo().frame(frame_ele);
		Thread.sleep(1000);
		
		driver.findElement(By.id("datepicker")).click();
		Thread.sleep(1000);
		

		do
		{
			System.out.println("Beore : Year on pg : ");
			//fetching actual year on web page
			String actual_year = driver.findElement(By.xpath("//span[@class=\"ui-datepicker-year\"]")).getText();
			System.out.println("Year on pg : "+actual_year);
			
			String actual_month = driver.findElement(By.xpath("//span[@class=\"ui-datepicker-month\"]")).getText();
			System.out.println("Month on pg : "+actual_month);
			
			System.out.println("Input Year : "+input_year);
			System.out.println("Input Month : "+input_month);
			System.out.println("Input Day : "+input_day);
			
			
			if((input_year.equalsIgnoreCase(actual_year)) && (input_month.equalsIgnoreCase(actual_month)))
			{
				List<WebElement> day_list = driver.findElements(By.xpath("//table//tbody//tr//td"));
				Thread.sleep(1000);
				
				for(WebElement all_day_val : day_list)
				{
					String Actual_day = all_day_val.getText();
					Thread.sleep(1000);
					
					if(input_day.equalsIgnoreCase(Actual_day))
					{
						// if matched then click on the day
						all_day_val.click();
						Thread.sleep(1000);
						break;
					}
				}
				break;
			}
			else
			{
				driver.findElement(By.xpath("//span[@class=\"ui-icon ui-icon-circle-triangle-w\"]")).click();
				Thread.sleep(1000);
			}
			
		}
		while(true);
		
		
	}

}
