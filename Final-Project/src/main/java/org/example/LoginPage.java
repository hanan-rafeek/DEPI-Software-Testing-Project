package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void login(String email, String password) {
        driver.get("https://co-workspace.tech");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.linkText("تسجيل الدخول"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[type='email']"))).sendKeys(email);

        driver.findElement(By.cssSelector("input[type='password']")).sendKeys(password);
        driver.findElement(By.cssSelector("button[type='submit']")).click();
    }
    public void loginAsAdmin(String email, String password) throws InterruptedException {
        driver.get("https://co-workspace.tech");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.linkText("تسجيل الدخول"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.partialLinkText("دخول لوحة الإدارة"))).click();

        wait.until(ExpectedConditions.urlContains("admin/login"));
        Thread.sleep(2000); // نستنى الصفحة تجهز

        WebElement emailInput = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("input[type='email']")));
        emailInput.clear();
        emailInput.sendKeys(email);

        WebElement passwordInput = driver.findElement(By.cssSelector("input[type='password']"));
        passwordInput.clear();
        passwordInput.sendKeys(password);

        driver.findElement(By.cssSelector("button[type='submit']")).click();

        wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("login")));
    }

}