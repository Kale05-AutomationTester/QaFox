package com.QARegistration;

import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

//Verify Resigistering account 
public class TC_RF_003 {
	@Test
	public void verifyAccoutWithAllFields() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://tutorialsninja.com/demo/");
		driver.findElement(By.xpath("//span[text()='My Account']")).click();
		driver.findElement(By.linkText("Register")).click();

		// Providing the necessary details
		driver.findElement(By.id("input-firstname")).sendKeys("Dnyana");
		driver.findElement(By.id("input-lastname")).sendKeys("kale");
		driver.findElement(By.id("input-email")).sendKeys(email());
		driver.findElement(By.id("input-telephone")).sendKeys("9876543210");
		driver.findElement(By.id("input-password")).sendKeys("kale@123");
		driver.findElement(By.id("input-confirm")).sendKeys("kale@123");
		driver.findElement(By.xpath("//input[@name='newsletter'] [@value='1']")).click();
		driver.findElement(By.name("agree")).click();
		driver.findElement(By.xpath("//input[@value='Continue']")).click();

		Assert.assertTrue(driver.findElement(By.linkText("Logout")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[text()='Success']")).isDisplayed());
		String expResultOne = "Your Account Has Been Created!";
		String expResultTwo = "Congratulations! Your new account has been successfully created!";
		String expResultThree = "You can now take advantage of member privileges to enhance your online shopping experience with us.";
		String expResultFour = "If you have ANY questions about the operation of this online shop, please e-mail the store owner.";
		String expResultFive = "A confirmation has been sent to the provided e-mail address. If you have not received it within the hour, please ";
		String expResultSix = "contact us";
		String actualResult = driver.findElement(By.id("content")).getText();
		Assert.assertTrue(actualResult.contains(expResultOne));
		Assert.assertTrue(actualResult.contains(expResultTwo));
		Assert.assertTrue(actualResult.contains(expResultThree));
		Assert.assertTrue(actualResult.contains(expResultFour));
		Assert.assertTrue(actualResult.contains(expResultFive));
		Assert.assertTrue(actualResult.contains(expResultSix));
		driver.findElement(By.linkText("Continue")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//a[text()='Edit your account information']")).isDisplayed());
		Thread.sleep(2000);
		driver.quit();
	}

	public static String email() {
		String email = new Date().toString().replaceAll(" ", "").replaceAll(":", "") + "@gmail.com";
		return email;
	}
}
