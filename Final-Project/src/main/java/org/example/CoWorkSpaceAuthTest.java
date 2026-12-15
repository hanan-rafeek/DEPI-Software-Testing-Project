package org.example;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CoWorkSpaceAuthTest {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 1. فتح الصفحة الرئيسية والانتقال لتسجيل الدخول
        driver.get("https://co-workspace.tech/");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(.,'تسجيل الدخول')]"))).click();

        // 2. تجربة دخول ببيانات غلط والتأكد من ظهور رسالة الخطأ
        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[type='email']")));
        WebElement passField = driver.findElement(By.cssSelector("input[type='password']"));
        WebElement loginBtn = driver.findElement(By.cssSelector("button[type='submit']"));

        emailField.sendKeys("wrong@test.com");
        passField.sendKeys("123456");
        loginBtn.click();

        WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.bg-red-50.text-red-700")));
        System.out.println("Error Message: " + errorMsg.getText());

        // 3. مسح الحقول وتجربة الدخول بالبيانات الصحيحة
        emailField = driver.findElement(By.cssSelector("input[type='email']"));
        passField = driver.findElement(By.cssSelector("input[type='password']"));
        emailField.clear();
        passField.clear();

        emailField.sendKeys("Admin@studylounge.com");
        passField.sendKeys("Password");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        // 4. انتظار الدخول للداشبورد وعمل تسجيل خروج
        wait.until(d -> !d.getCurrentUrl().contains("/login"));
        System.out.println("Logged in URL: " + driver.getCurrentUrl());

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(.,'تسجيل الخروج') or contains(.,'Logout')] | //a[contains(.,'تسجيل الخروج') or contains(.,'Logout')]")
        )).click();

        // 5. التأكد من الرجوع لصفحة الدخول ومنع فتح الداشبورد مباشرة
        wait.until(ExpectedConditions.urlContains("/login"));
        driver.get("https://co-workspace.tech/admin/dashboard");
        wait.until(ExpectedConditions.urlContains("/login"));
        System.out.println("After Logout Redirect: " + driver.getCurrentUrl());

        driver.quit();
    }
}