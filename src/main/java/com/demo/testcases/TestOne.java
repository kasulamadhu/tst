package com.demo.testcases;

import org.testng.annotations.Test;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class TestOne {

	@Test(priority = 1)
	public void basiccotrols() {
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.hyrtutorials.com/p/basic-controls.html");
		driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("madhavi");

	}

	@Test(priority = 2)
	public void dropdowns() {
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
		WebElement mm = driver.findElement(By.id("course"));
		mm.click();
		Select obj = new Select(mm);
		obj.selectByIndex(2);
	}

	@Test(priority = 3)
	public void alerts() throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.hyrtutorials.com/p/alertsdemo.html");
		driver.findElement(By.id("alertBox")).click();
		Thread.sleep(1000);
		driver.switchTo().alert().accept();
	}

	@Test(priority = 4)
	public void windowhandle() throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
		String windowhan = driver.getWindowHandle();
		driver.findElement(By.id("newWindowBtn")).click();
		Thread.sleep(3000);
		Set<String> handles = driver.getWindowHandles();
		for (String string : handles) {
			if (!string.equals(windowhan)) {
				driver.switchTo().window(string);
				driver.switchTo().window(string).manage().window().maximize();

			}
		}
	}

	@Test(priority = 5)
	public void frame() throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.hyrtutorials.com/p/frames-practice.html");
		driver.manage().window().maximize();
		driver.switchTo().frame("frm1");
		WebElement kk = driver.findElement(By.id("course"));
		kk.click();
		Select sai = new Select(kk);
		sai.selectByIndex(2);
		driver.switchTo().defaultContent();
		driver.switchTo().frame("frm2");
		driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("madhavi");
		driver.switchTo().defaultContent();
	}
}