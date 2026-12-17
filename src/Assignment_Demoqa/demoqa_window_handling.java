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
import org.openqa.selenium.support.ui.Select;

public class demoqa_window_handling {

	static String input_year = "2023";
	static String input_month = "January";
	static String input_day = "13";
	
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://demoqa.com/");
		Thread.sleep(1000);
		
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,200)");
		Thread.sleep(1000);
		
		
		//----- Elements -----
		driver.findElement(By.linkText("Elements")).click();
//		Thread.sleep(1000);
		
//		driver.navigate().refresh();
//		Thread.sleep(1000);
		
		//----- Text box -----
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
//		Thread.sleep(1000);
		
		
		//----- Buttons -----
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
		Thread.sleep(1000);
			
		//----- Links -----
		WebElement link_ele = driver.findElement(By.xpath("//span[text()='Links']"));
		System.out.println("Text on hyperlink : "+link_ele.getText());
//		Actions actions_link = new Actions(driver);
//		actions_link.click(link_ele).perform();
		Thread.sleep(1000);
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
		Thread.sleep(1000);		
		
		//----- Alerts -----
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
		Thread.sleep(1000);
		alert.accept();
		Thread.sleep(1000);
		
		
		//----- Widgets -----
		WebElement widgets_ele = driver.findElement(By.xpath("//div[text()='Widgets']"));
		js.executeScript("arguments[0].scrollIntoView()", widgets_ele);
		Thread.sleep(1000);
		
		widgets_ele.click();
		Thread.sleep(1000);
		
		
		//----- Date Picker -  simple -----
		driver.findElement(By.xpath("//span[text()='Date Picker']")).click();
		Thread.sleep(1000);
		
		Actions actions_pgup = new Actions(driver);
		actions_pgup.keyDown(Keys.PAGE_UP).perform();
		Thread.sleep(1000);
		
		driver.findElement(By.id("datePickerMonthYearInput")).click();
		Thread.sleep(1000);
		
		WebElement year_ele = driver.findElement(By.xpath("//select[@class=\"react-datepicker__year-select\"]"));
		Select select_year = new Select(year_ele);
		select_year.selectByValue("2012");
		Thread.sleep(1000);
		
		WebElement month_ele = driver.findElement(By.xpath("//select[@class=\"react-datepicker__month-select\"]"));
		Select select_month = new Select(month_ele);
		select_month.selectByValue("0");
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//div[@class=\"react-datepicker__day react-datepicker__day--017\"]")).click();
		Thread.sleep(1000);
		
		//----- Date Picker - with logic -----
//		driver.findElement(By.id("dateAndTimePickerInput")).click();
//		Thread.sleep(1000);
//		
//		do
//		{
//			String actual_year = driver.findElement(By.xpath("//span[@class=\"react-datepicker__year-read-view--selected-year\"]")).getText();
//			
//			String actual_month = driver.findElement(By.xpath("//span[@class=\"react-datepicker__month-read-view--selected-month\"]")).getText();
//			
//			if((input_year.equalsIgnoreCase(actual_year)) && (input_month.equalsIgnoreCase(actual_month)))
//				{
//					List<WebElement> list_day = 
//				}
//			
//			
//		}
//		while(true);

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
		actions_slider.dragAndDropBy(slider_obj_ele, 0, 100).perform();
		Thread.sleep(1000);
		
		driver.navigate().refresh();
		Thread.sleep(1000);
		
		Actions actions_page_down = new Actions(driver);
		actions_page_down.keyDown(Keys.PAGE_DOWN).perform();
		actions_page_down.keyDown(Keys.PAGE_DOWN).perform();
		actions_page_down.keyDown(Keys.PAGE_DOWN).perform();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//span[text()='Tool Tips']")).click();
		Thread.sleep(1000);
		
		actions_page_down.keyDown(Keys.PAGE_UP).perform();
		actions_page_down.keyDown(Keys.PAGE_UP).perform();
		Thread.sleep(1000);
		
		String tool_tip_text = driver.findElement(By.id("toolTipButton")).getText();
		System.out.println("Tool Tip Text : "+tool_tip_text);
		Thread.sleep(1000);
		
		WebElement select_menu_option = driver.findElement(By.xpath("//span[text()='Select Menu']"));
		js.executeScript("arguments[0].scrollIntoView()",select_menu_option);
		Thread.sleep(1000);
		
		select_menu_option.click();
		Thread.sleep(1000);
		
		actions_page_down.keyDown(Keys.PAGE_UP).perform();
		actions_page_down.keyDown(Keys.PAGE_UP).perform();
		Thread.sleep(1000);
		
		// select_1 ??
		WebElement select_1_ele = driver.findElement(By.id("react-select-2-input"));
		Select select_1 = new Select(select_1_ele);
		select_1.selectByIndex(2);
		Thread.sleep(1000);
		
		//select_2 ??

		//select_3
		WebElement select_3_ele = driver.findElement(By.id("oldSelectMenu"));
		Select select_3 = new Select(select_3_ele);
		select_3.selectByValue("3");
		Thread.sleep(1000);
		
		actions_page_down.keyDown(Keys.PAGE_DOWN).perform();
		Thread.sleep(1000);
		
		//select_4 ??
		
		//select_5 
		WebElement select_5_ele = driver.findElement(By.name("cars"));
		Thread.sleep(1000);
		
		Select select_5 = new Select(select_5_ele);
		select_5.selectByValue("audi");
		Thread.sleep(1000);


		
		driver.quit();
		
		
		
		
		
		
	}

}
