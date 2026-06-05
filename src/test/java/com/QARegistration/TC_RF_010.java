package com.QARegistration;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TC_RF_010 {
	@Test
	public void vrifyingRegsiterAccountUsingInvalideEmail() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://tutorialsninja.com/");
		driver.findElement(By.xpath("//span[text()='My Account']"));
		driver.findElement(By.linkText("Register")).click();
		driver.findElement(By.id("input-firstname")).sendKeys("Dnyana");
		driver.findElement(By.id("input-lastname")).sendKeys("kale");
		 driver.findElement(By.id("input-email")).sendKeys("kale");
		 driver.findElement(By.id("input-telephone")).sendKeys("123456");
		driver.findElement(By.id("input-password")).sendKeys("kale@123");
		driver.findElement(By.id("input-confirm")).sendKeys("kale@123");
		driver.findElement(By.xpath("//input[@name='newsletter'][@value='1']")).click();
		driver.findElement(By.name("agree")).click();
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		
	}

}
