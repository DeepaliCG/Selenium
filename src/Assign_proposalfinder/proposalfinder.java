package Assign_proposalfinder;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class proposalfinder {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver = new ChromeDriver();
		
		driver.navigate().to("https://proposalfinder.com/create-wedding-profile");
		Thread.sleep(1000);
		
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		//click on edit button from basic info section
		driver.findElement(By.xpath("//input[@class='basic-edit edit section-btn']")).click();
		Thread.sleep(1000);
		
		//-----------------------first name-----------------------
		driver.findElement(By.id("cp-fname")).sendKeys("Deepali");
		Thread.sleep(1000);
		
		//-----------------------middle name-----------------------
		driver.findElement(By.xpath("//input[@placeholder=\"Middle Name\"]")).sendKeys("Chetan");
		Thread.sleep(1000);
		
		//-----------------------last name-----------------------
		driver.findElement(By.id("cp-lname")).sendKeys("Gaikwad");
		Thread.sleep(1000);
		
		//-----------------------weight-----------------------
		driver.findElement(By.xpath("//input[@placeholder=\"Weight(Kg)\"]")).sendKeys("46");
		Thread.sleep(1000);
		
		//-----------------------gender-----------------------
		WebElement gender_ele = driver.findElement(By.id("cp-gender"));
		
		//enable field
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		//removing disabled attribute
		js.executeScript("arguments[0].removeAttribute(\"disabled\")", gender_ele);
		
		//selecting from drop down list
		Select select = new Select(gender_ele);
		select.selectByValue("F");
		Thread.sleep(1000);
		
		//-----------------------graduate-----------------------
		WebElement graduate_ele = driver.findElement(By.id("cp-gtype"));
		
		//removing disabled attribute
		js.executeScript("arguments[0].removeAttribute(\"disabled\")", graduate_ele);
		Thread.sleep(1000);
		
		//selecting any value from drop down
		Select select_graduate = new Select(graduate_ele);
		select_graduate.selectByValue("3");
		Thread.sleep(1000);
		
		//-----------------------body type-----------------------
		WebElement body_type_ele = driver.findElement(By.id("cp-body-type"));
				
		//removing disabled attribute
		js.executeScript("arguments[0].removeAttribute(\"disabled\")", body_type_ele);
		Thread.sleep(1000);
		
		//selecting values from drop down
		Select select_body_type = new Select(body_type_ele);
		select_body_type.selectByValue("2");
		Thread.sleep(1000);
		
		//-----------------------Languages Known-----------------------
		
		
		driver.close();

	}

}
