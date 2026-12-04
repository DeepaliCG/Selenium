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
		
		WebElement lang_ele = driver.findElement(By.xpath("//div[@class=\"mutliSelect multiSel_Language\"]"));

		System.out.println("Status of language : "+lang_ele.isEnabled());
		
		System.out.println("before removing type = hidden");
		
//		js.executeScript("arguments[0].setAttribute('type','text')");
		
		System.out.println("after removing type = hidden");
		
//		Select select_lang = new Select(lang_ele);
//		
//		select_lang.selectByValue("Gujarati");
//		Thread.sleep(1000);

		//-----------------------Date of Birth-----------------------
//		WebElement dob_ele = driver.findElement(By.id("cp-dob"));
//		js.executeScript("arguments[0].removeAttribute[\"disabled\"]", dob_ele);
//		Thread.sleep(1000);
//		js.executeScript("arguments[0].removeAttribute(\"readonly\")", dob_ele);
//		Thread.sleep(1000);
		
		//-----------------------Blood Group-----------------------
		WebElement blood_grp_ele = driver.findElement(By.id("cp-bgroup"));
		js.executeScript("arguments[0].removeAttribute(\"disabled\")",blood_grp_ele);
		
		Select select_blood_grp = new Select(blood_grp_ele);
		select_blood_grp.selectByValue("2");
		Thread.sleep(1000);
		
		//-----------------------Religion-----------------------
		WebElement religion_ele = driver.findElement(By.id("cp-religion"));
		
		js.executeScript("arguments[0].removeAttribute(\"disabled\")", religion_ele);
		Thread.sleep(1000);
		Select select_religion = new Select(religion_ele);
		Thread.sleep(1000);
		select_religion.selectByValue("1");
		Thread.sleep(1000);
		

		//-----------------------HIV-----------------------
		
		WebElement hiv_ele = driver.findElement(By.id("cp-hiv"));
		
		js.executeScript("arguments[0].removeAttribute(\"disabled\")", hiv_ele);
		
		Select select_hiv = new Select(hiv_ele);
		select_hiv.selectByValue("N");
		Thread.sleep(1000);
		
		//-----------------------Caste-----------------------
		
		WebElement caste_ele = driver.findElement(By.id("cp-caste"));
		
		js.executeScript("arguments[0].removeAttribute(\"disabled\")", caste_ele);
		
		Select select_caste = new Select(caste_ele);
		select_caste.selectByValue("353");
		Thread.sleep(1000);
		
		//-----------------------srolling page down------------------------------------------
		
		js.executeScript("window.scrollBy(0,100)");
		Thread.sleep(1000);
		
		//-----------------------Marital Statu-----------------------
		
		WebElement marital_status_ele = driver.findElement(By.id("cp-mstatus"));
		
		Select select_marital_status = new Select(marital_status_ele);
		select_marital_status.selectByValue("D");
		Thread.sleep(1000);
		
		//-----------------------Challenged-----------------------
		WebElement challanged_ele = driver.findElement(By.id("cp-challenged"));
		
		js.executeScript("arguments[0].removeAttribute(\"disabled\")", challanged_ele);
		
		Select select_challenged = new Select(challanged_ele);
		select_challenged.selectByValue("Y");
		Thread.sleep(1000);
		
		
		//-----------------------Diseased-----------------------

		WebElement diseased_ele = driver.findElement(By.id("cp-diseased"));
		
		js.executeScript("arguments[0].removeAttribute(\"disabled\")", diseased_ele);
		
		Select select_diseased = new Select(diseased_ele);
		select_diseased.selectByValue("Y");
		Thread.sleep(1000);
		
		
		//-----------------------Living Together------------------------------------------
		WebElement living_tog_ele = driver.findElement(By.id("cp-hc-living-together"));
		
		js.executeScript("arguments[0].removeAttribute(\"disabled\")", living_tog_ele);
		
		Select select_living_tog = new Select(living_tog_ele);
		select_living_tog.selectByValue("Y");
		Thread.sleep(1000);
		

		//-----------------------Smoking------------------------------------------
		
		WebElement smoking_ele = driver.findElement(By.id("cp-smoking"));
		
		js.executeScript("arguments[0].removeAttribute(\"disabled\")", smoking_ele);
		Thread.sleep(1000);
		Select select_smoking = new Select(smoking_ele);
		select_smoking.selectByValue("Y");
		Thread.sleep(1000);
		
		
		//-----------------------Mother Tongue------------------------------------------
		
		WebElement mother_ton_ele = driver.findElement(By.id("cp-mothertongue"));
		
		Select select_mother_ton = new Select(mother_ton_ele);
		select_mother_ton.selectByValue("35");
		Thread.sleep(1000);
		
		//-----------------------Drinking------------------------------------------
		
		WebElement drinking_ele = driver.findElement(By.id("cp-drinking"));
		
		js.executeScript("arguments[0].removeAttribute(\"disabled\")", drinking_ele);
		
		Select select_drinking = new Select(drinking_ele);
		select_drinking.selectByValue("N");
		Thread.sleep(1000);
		
		//-----------------------Height------------------------------------------
		WebElement height_ele = driver.findElement(By.id("cp-height"));
		
		Select select_height = new Select(height_ele);
		select_height.selectByValue("60");
		Thread.sleep(1000);
		
		//-----------------------Current City------------------------------------------
		driver.findElement(By.id("cc-tmc-search-city")).sendKeys("MUM");
		
		Thread.sleep(1000);
		
		
		//-----------------------srolling page down------------------------------------------
		
		js.executeScript("window.scrollBy(0,100)");
		Thread.sleep(1000);
		
		
		//-----------------------Complexion------------------------------------------
		WebElement comp_ele = driver.findElement(By.id("cp-complexion"));
		
		Select select_comp = new Select(comp_ele);
		select_comp.selectByValue("2");
		Thread.sleep(1000);
			
		//-----------------------Hometown City------------------------------------------
		driver.findElement(By.id("hc-tmc-search-city")).sendKeys("MUM");
		Thread.sleep(1000);
		
		//-----------------------Diet------------------------------------------
		
		WebElement diet_ele = driver.findElement(By.id("cp-diet"));
		
		Select select_diet = new Select(diet_ele);
		select_diet.selectByValue("3");
		Thread.sleep(1000);
		

		
		
		
//		driver.close();

	}

}
