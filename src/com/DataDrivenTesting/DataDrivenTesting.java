package com.DataDrivenTesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Utilites.Helper;

import library.Reusability;

public class DataDrivenTesting {
	public WebDriver driver;
	@Test(dataProvider ="practicetestautomation")
	public void DatedrivenTesting(String username, String password) throws  Exception {
		driver=Helper.startBrowser("Chrome");
		driver.get("https://practicetestautomation.com/practice-test-login/");
		Reusability.capturesscreenshot(driver, "Step 1. Login to Application.");
		
		driver.findElement(By.id("username")).sendKeys("student");
		driver.findElement(By.name("password")).sendKeys("Password123");
		driver.findElement(By.xpath("//button[@id='submit']")).click();

		Reusability.capturesscreenshot(driver, "Step 2. Close Application.");
	}
		@DataProvider(name = "practicetestautomation")
		public Object[][] passData(){
			Object[][] data =new Object[3][2];
			data[0][0] ="student";
			data[0][1] ="Password123";
			
			data[1][0] ="student";
			data[1][1] ="Password123";
			
			data[2][0] ="admin";
			data[2][1] ="password";
			
			return data;
		}
		@AfterMethod
		public void tearDown() {
			driver.quit();
		
	}

}
