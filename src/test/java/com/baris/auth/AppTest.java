package com.baris.auth;


import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;
import java.time.Duration;

public class AppTest{
WebDriver driver;
WebDriverWait wait;

@BeforeMethod
public void setUp() {
    WebDriverManager.chromedriver().setup();
    driver = new ChromeDriver();
    driver.manage().window().maximize();
    wait = new WebDriverWait(driver, Duration.ofSeconds(10));
}
@Test
public void shouldLoginSuccessfully() throws InterruptedException
{
    driver.get("https://practice.qabrains.com/");

    WebElement userEmailBox = driver.findElement(By.id("email"));
    userEmailBox.sendKeys("qa_testers@qabrains.com");

    WebElement userPasswordBox = driver.findElement(By.xpath("//*[@id=\"password\"]"));
    userPasswordBox.sendKeys("Password123");

    WebElement LoginBtn = driver.findElement(By.xpath("//*[@id=\"home-page\"]/div/div[1]/form/button"));
    LoginBtn.click();
    Thread.sleep(1000);

    WebElement logoutButton = driver.findElement(By.cssSelector(".btn-submit.uppercase.flex.items-center"));
    logoutButton.click();

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    WebElement loginSuccessText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"success-msg\"]/div[2]/h2")));

    Assert.assertTrue(loginSuccessText.isDisplayed(),"Login başarılı ekranı görüntülenmedi!");
Thread.sleep(1000);
    driver.close();


}
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
