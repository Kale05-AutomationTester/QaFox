 package com.QARegistration;

import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_RF_001 {
	@Test
	public void verifyRegisterWithMandatoryFielsd() {
	
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/");
	
		driver.findElement(By.xpath("//span[text()='My Account']")).click(); // Step1 : click on myAccount link
		driver.findElement(By.linkText("Register")).click(); // S2: click on register link
		
		// S3 : Details of User For Creating An Account 
		driver.findElement(By.id("input-firstname")).sendKeys("Dnyana");
		driver.findElement(By.id("input-lastname")).sendKeys("kale");
		driver.findElement(By.id("input-email")).sendKeys(generateEmail());
		driver.findElement(By.id("input-telephone")).sendKeys("9876543210");
		driver.findElement(By.id("input-password")).sendKeys("12345");
		driver.findElement(By.id("input-confirm")).sendKeys("12345");
		driver.findElement(By.name("agree")).click();
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//a[text()='Logout']")).isDisplayed());
				String expectedHeadling = "Your Account Has Been Created!";
		Assert.assertEquals(driver.findElement(By.xpath("//div[@id='content']//h1")).getText(),expectedHeadling);
		String  actualProperDetalisOne = "Congratulations! Your new account has been successfully created!";
		String actualProperDetalisTwo = "You can now take advantage of member privileges to enhance your online shopping experience with us.";
		String actualProperDetalisThree = "If you have ANY questions about the operation of this online shop, please e-mail the store owner.";
		String actualProperDetailsFour = "A confirmation has been sent to the provided e-mail address. If you have not received it within the hour, please";
		String expectedProperDetails = driver.findElement(By.id("content")).getText();
		Assert.assertTrue(expectedProperDetails.contains(actualProperDetalisOne));
		Assert.assertTrue(expectedProperDetails.contains(actualProperDetalisTwo));
		Assert.assertTrue(expectedProperDetails.contains(actualProperDetalisThree));
		Assert.assertTrue(expectedProperDetails.contains(actualProperDetailsFour));
		driver.findElement(By.xpath("//a[text()='Continue']")).click();
		Assert.assertTrue(driver.findElement(By.linkText("Edit your account information")).isDisplayed());
		driver.quit();
					}
	public  String generateEmail() {
		return  new Date().toString().replaceAll(" ", "").replaceAll("\\:", "") +"@gmail.com";
		
	}

}
