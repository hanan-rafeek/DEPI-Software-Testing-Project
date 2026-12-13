
package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class LoginTest {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.get("https://co-workspace.tech/login");

        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector("input[type='email']")))
                    .sendKeys("qa.owner.h01@example.com");

            driver.findElement(By.cssSelector("input[type='password']"))
                    .sendKeys("password");

            driver.findElement(By.xpath("//button[contains(.,'تسجيل الدخول')]"))
                    .click();

            wait.until(ExpectedConditions.not(
                    ExpectedConditions.urlContains("/login")));

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[normalize-space()='لوحة التحكم']")));

            System.out.println("Login: Pass");

        } catch (Exception e) {
            System.out.println("Login: Fail");
            System.out.println(e.getMessage());
        }
    }
}
